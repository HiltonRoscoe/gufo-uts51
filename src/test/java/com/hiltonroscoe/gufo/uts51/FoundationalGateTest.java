package com.hiltonroscoe.gufo.uts51;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Spine plus the sequence module.
 * The spine files declare no domain class.
 * Citation records stay in {@code ontology/references.ttl} and are checked
 * by a second gate so the citation vocabulary stays out of the spine reasoner.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/uts51#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String CITATION = "https://hiltonroscoe.com/ns/gufo/citation#";
    private static final String SEQUENCES = NS + "sequences";
    private static final String REFERENCES = "https://hiltonroscoe.com/ns/gufo/uts51/references#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final ProvisionExtractor.Conformance CONFORMANCE =
            "iso".equals("original")
                    ? ProvisionExtractor.Conformance.ISO
                    : ProvisionExtractor.Conformance.RFC_2119;

    /** T2 and T1 IRIs. A reasoned module does not owl:imports any of these. */
    private static final List<String> NOT_IMPORTED = List.of(
            "https://hiltonroscoe.com/ns/gufo/uax15#",
            "https://hiltonroscoe.com/ns/gufo/uax29#",
            "https://hiltonroscoe.com/ns/gufo/uax31#",
            "https://hiltonroscoe.com/ns/gufo/uax18#",
            "https://hiltonroscoe.com/ns/gufo/uax35#",
            CITATION,
            "https://hiltonroscoe.com/ns/gufo/grove#",
            "https://hiltonroscoe.com/ns/gufo/xdm#",
            "https://hiltonroscoe.com/ns/gufo/xpath-functions#",
            "https://hiltonroscoe.com/ns/gufo/serialization#");

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var spine = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        var files = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/sequences.ttl"),
                ROOT.resolve("ontology/sequences-abox.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        assertEquals(0, domainClassCount(spine));
        assertTrue(domainClassCount(List.of(ROOT.resolve("ontology/sequences.ttl"))) > 0);

        for (var relative : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/sequences.ttl",
                "ontology/sequences-abox.ttl",
                "ontology/clauses.ttl",
                "ontology/coverage.ttl",
                "cq/foundational-cq.ttl",
                "cq/sequences-cq.ttl")) {
            var text = Files.readString(ROOT.resolve(relative), StandardCharsets.UTF_8);
            assertFalse(text.contains("uts51:Document"), relative);
            assertNoImports(relative, text);
        }
        assertFalse(Files.exists(ROOT.resolve("ontology/smoke-test.ttl")));

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(manifest, editionManifest(editions), "re-extracting the pinned edition changed the manifest");
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(provisions, provisionsTable(editions), "re-extracting the pinned edition changed the provisions");
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var cqs = new ArrayList<CqSpec>();
        cqs.addAll(CqCatalog.read(ROOT.resolve("cq/foundational-cq.ttl")));
        cqs.addAll(CqCatalog.read(ROOT.resolve("cq/sequences-cq.ttl")));
        var ids = cqs.stream().map(CqSpec::id).toList();
        assertTrue(ids.contains("imports-gufo"), ids.toString());
        assertTrue(ids.contains("imports-markup"), ids.toString());
        assertTrue(ids.contains("six-emoji-properties"), ids.toString());
        assertTrue(ids.contains("fifth-emoji-property"), ids.toString());
        assertTrue(ids.contains("text-presentation-sequence-is-emoji-sequence"), ids.toString());
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = sibling("gufo-markup");
        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(SEQUENCES, ROOT.resolve("ontology/sequences.ttl"))),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    @Test
    void citationRecordsStayOutOfTheSpine() throws Exception {
        Path references = ROOT.resolve("ontology/references.ttl");
        String text = Files.readString(references, StandardCharsets.UTF_8);
        for (String iri : NOT_IMPORTED) {
            if (CITATION.equals(iri)) {
                continue;
            }
            assertFalse(text.contains("owl:imports <" + iri + ">"), iri);
        }
        assertTrue(text.contains("owl:imports <" + CITATION + ">"));
        assertEquals(0, domainClassCount(List.of(references)));

        var cqs = CqCatalog.read(ROOT.resolve("cq/references-cq.ttl"));
        assertEquals(List.of("cited-editions-differ"), cqs.stream().map(CqSpec::id).toList());

        var gate = new Gate(REFERENCES, List.of(references), List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, sibling("gufo-markup")),
                new SupportOntology(CITATION, sibling("gufo-citation")),
                new SupportOntology(NS, ROOT.resolve("ontology/foundational.ttl"))),
                List.of(Bundled.gufoShapes()), cqs, null);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static void assertNoImports(String relative, String text) {
        for (String iri : NOT_IMPORTED) {
            assertFalse(text.contains("owl:imports <" + iri + ">"), relative + " imports " + iri);
        }
    }

    private static Path sibling(String name) {
        Path file = ROOT.resolve("..").resolve(name).resolve("ontology");
        file = "gufo-citation".equals(name)
                ? file.resolve("gufo-citation.ttl")
                : file.resolve("foundational.ttl");
        file = file.normalize();
        assertTrue(Files.isRegularFile(file), "sibling ontology is required and was not found: " + file);
        return file;
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, CONFORMANCE);
        }
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
