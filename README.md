# gUFO-Unicode Emoji

A gUFO specification ontology of Unicode Emoji, Unicode Technical Standard #51, Version 18.0, revision 31, dated 2026-08-28, editors Mark Davis and Ned Holbrook. Namespace `https://hiltonroscoe.com/ns/gufo/uts51#`. Turtle prefix `uts51`.

The pinned edition is `references/tr51-31.html`. The undated report URL is not the pin. The clause map is `docs/clause-map.md`.

The spine imports gUFO and `https://hiltonroscoe.com/ns/gufo/markup#` only. Domain classes are in `ontology/sequences.ttl`. Citation records for UAX #15, UAX #29, UAX #31, UTS #18, and CLDR / UTS #35 are in `ontology/references.ttl`, which imports `https://hiltonroscoe.com/ns/gufo/citation#`. The spine does not. Those cited editions are the undated latest URLs. The modeled editions are the dated editions named in each ontology's spine comment. None of those ontologies is imported. The Unicode Standard, UAX #14, UTR #36, UTR #23, and the emoji data files are citations with no ontology. No character class of those documents is declared here.

`ci/upstream.lock` names default branches. It does not pin a commit.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. The spine declares `cov:clauseNumber` and does not import the vocabulary.

The ontology, the clause map, and the competency questions are CC BY 4.0. The HTML edition stays under the Unicode Terms of Use. See `LICENSE`.

```powershell
./ci/gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the gUFO use-rules audit, the competency catalogs, and a coverage entry for every leaf. A negative question is an inconsistency probe or an asserted `owl:disjointWith`. Definitions in the Turtle are original wording. `uts51:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

```
references/tr51-31.html          pinned edition
ontology/foundational.ttl        spine. Imports gUFO and markup. No domain class
ontology/foundational-abox.ttl   host publication and T4 citations
ontology/sequences.ttl           emoji classes
ontology/sequences-abox.ttl      examples
ontology/references.ttl          T2 citation records, outside the spine reasoner
ontology/clauses.ttl             leaf manifest
ontology/coverage.ttl            one Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv          requirement rows from that extraction
cq/                              competency-question catalogs the gate executes
docs/clause-map.md               clause to phase map
```
