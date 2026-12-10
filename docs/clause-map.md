# Clause map

Pinned edition: Unicode Emoji, Unicode Technical Standard #51, Version 18.0, revision 31, 2026-08-28, editors Mark Davis and Ned Holbrook. File: `references/tr51-31.html`. The undated URL `https://www.unicode.org/reports/tr51/` served the same bytes on the day this pin was taken. The pin is the dated file. No corrigendum of revision 31 is pinned.

Namespace `https://hiltonroscoe.com/ns/gufo/uts51#`, prefix `uts51`. The spine imports `http://purl.org/nemo/gufo#` and `https://hiltonroscoe.com/ns/gufo/markup#` only. Domain classes are in `ontology/sequences.ttl`, which imports the spine. Citation records are in `ontology/references.ttl`, which imports the spine and `https://hiltonroscoe.com/ns/gufo/citation#`. The spine does not import the citation vocabulary. No module uses `markup:alignsWith`.

## Reference rows

The cited edition is the bibliographic entry in revision 31. The modeled edition is the edition string in that ontology's spine comment. "Latest version" does not make the strings the same document-edition-date.

| Document | Cited edition | Ontology and modeled edition | Row |
|---|---|---|---|
| UAX #15 | UAX #15: Unicode Normalization Forms, undated latest, `https://www.unicode.org/reports/tr15/` | `https://hiltonroscoe.com/ns/gufo/uax15#` models UAX #15 revision 58, 2026-08-12, Unicode 18.0.0 | T2. Annex C uses the 32-code-point Stream-Safe buffer as a length limit. That limit is not a normalization form. Not an import, not a subclass, no alignment property |
| UAX #29 | UAX #29: Unicode Text Segmentation, undated latest, `https://www.unicode.org/reports/tr29/` | `https://hiltonroscoe.com/ns/gufo/uax29#` models UAX #29 revision 49, 2026-09-01, Unicode 18.0.0 | T2. ED-17 notes that an emoji sequence is one grapheme cluster. That is a segmentation fact. Emoji sequence identity stays in this namespace. Not an import, not a subclass, no alignment property |
| UAX #31 | UAX #31: Unicode Identifiers and Syntax, undated latest, `https://www.unicode.org/reports/tr31/` | `https://hiltonroscoe.com/ns/gufo/uax31#` models UAX #31 revision 45, 2026-09-01, Unicode 18.0.0 | T2. Section 4 points at that annex for an emoji profile of Pattern_Syntax. This ontology does not define identifiers. Not an import, not a subclass, no alignment property |
| UTS #18 | UTS #18: Unicode Regular Expressions, undated latest, `https://www.unicode.org/reports/tr18/` | `https://hiltonroscoe.com/ns/gufo/uax18#` models Unicode Technical Standard #18, Unicode Regular Expressions, revision 25, 2025-01-16 | T2. Section 1.4.6 points there for string properties. The repository is `gufo-uax18`. Not an import, not a subclass, no alignment property |
| CLDR and UTS #35 | CLDR, `https://cldr.unicode.org/`, and the undated LDML specification `https://www.unicode.org/reports/tr35/` | `https://hiltonroscoe.com/ns/gufo/uax35#` models CLDR version 49, Unicode Common Locale Data & Rules (CLDR), UTS #35, 2026-10-21, directory tr35-79 | T2. Collation, short names, annotations, region subtags, the locale extension, and script codes are that standard. Not an import, not a subclass, no alignment property |
| The Unicode Standard | The Unicode Standard, latest version, `https://www.unicode.org/versions/latest/` | `gufo-unicode-core` has no ontology | T4. Character identity, the Name property, and case mapping stay there. No character class of the Unicode Standard is declared here |
| UAX #14 | UAX #14: Unicode Line Breaking Algorithm, undated latest, `https://www.unicode.org/reports/tr14/` | `gufo-uax14` has no ontology | T4. Extended_Pictographic is used so that future emoji ZWJ sequences do not break lines. Line breaking is not an emoji class |
| UTR #36 | UTR #36: Unicode Security Considerations, undated latest, `https://www.unicode.org/reports/tr36/` | no ontology | T4. Annex B points there for characters that look the same. Not an import |
| UTR #23 | UTR #23: The Unicode Character Property Model, undated latest, `https://www.unicode.org/reports/tr23/` | no ontology | T4. Section 1.4.6 points there for properties of strings. Not an import |
| emoji-data, emoji-charts, JSources | The 18.0 data-file URLs and the chart URLs in the bibliography, plus `EmojiSources.txt` as the latest UCD file | no ontology | T4. Membership tables and illustrations. The files are not pinned as edition text, because a `.txt` under `references/` would be re-extracted as the edition |

T1 does not match. This standard is not the grove, XDM, the function library, or serialization. T3 does not match. The text does not say that a modeled edition's axioms hold for every edition it allows.

## Phases

P1 is the spine: the host publication and the T4 citations. No domain class.

P2 is `ontology/sequences.ttl`: the emoji classes defined by ED-3 through ED-28, Annex A, and clauses C1 through C3, plus the examples in `ontology/sequences-abox.ttl`.

## Leaves

A leaf is a section that states a definition, a conformance clause, a validity rule, or a claim this ontology either encodes or records. Sample tables, the bibliography, the modification list, and acknowledgments are not leaves. Subsections of section 2 other than 2.11 are not leaves; the parent records that guidance, and 2.11 states an order of its own. B.1, B.2, and the Annex C samples are not leaves; they illustrate the annex leaf.

| Leaf | Status | What this ontology does |
|---|---|---|
| 1.4.1 Emoji Characters | encoded | `EmojiCharacter`, `ExtendedPictographicCharacter`, `EmojiComponent`. An emoji character is the Emoji property. Extended pictographic is not a subclass of emoji. Emoji component is not a subclass of emoji and is not disjoint from it |
| 1.4.2 Emoji Presentation | encoded | `DefaultEmojiPresentationCharacter` is the Emoji_Presentation property and a subclass of emoji character. `DefaultTextPresentationCharacter` is the complement of that property, disjoint from the default emoji presentation, and not a subclass of emoji character |
| 1.4.3 Emoji and Text Presentation Sequences | encoded | The two selectors are U+FE0E and U+FE0F. A text presentation sequence is not an emoji sequence. An emoji presentation sequence is a core sequence and is not an emoji character. Valid pairs are the variation-sequence file, recorded under A.1 |
| 1.4.4 Emoji Modifiers | encoded | `EmojiModifier` and `EmojiModifierBase` are subclasses of emoji character. An emoji modifier sequence is a core sequence and is not an emoji character |
| 1.4.5 Emoji Sequences | encoded | An emoji sequence is exactly one of a core sequence, a ZWJ sequence, or a tag sequence. A core sequence is exactly one of an emoji character, an emoji presentation sequence, a keycap sequence, a modifier sequence, or a flag sequence. A singleton regional indicator is not a flag sequence. Tag characters alone are not a tag sequence. ED-10 and ED-14b are removed and are not classes |
| 1.4.6 Emoji Sets | encoded | `RgiEmoji` is the subset recommended for general interchange, not every valid emoji. `RgiFlagSequence` and `NonRgiValidFlagSequence` are disjoint subclasses of flag sequence. Which strings are in each data-file set is recorded under A.1 |
| 1.4.7 Notation | recorded | Formal names are the Unicode Name property. Lowercase names are CLDR short names. Those strings are not copied here |
| 1.4.8 Property Stability | recorded | Stability is per version of the emoji data files. The case-mapping counterexample reads the Unicode case tables |
| 1.4.9 EBNF and Regex | recorded | The scan expression is a superset and still needs a validity test against the data files |
| 1.5 Conformance | encoded | `EmojiConstraint` individuals for C1, C2, and C3. A C3 failure is `EmojiViolation`. The subject is `EmojiImplementation` |
| 1.5.1 Collation | recorded | Collation is a version of CLDR. The algorithm is not axiomatized here |
| 1.5.2 Versioning | recorded | The version table is a historical list through Emoji 18.0, Unicode 18.0, 2026-09-15 |
| 2 Design Guidelines | recorded | Display, gender, hair, color, and direction guidance is about glyphs, fonts, and keyboards. The grammar is in 1.4.5 |
| 2.11 Order of Emoji ZWJ Sequences | recorded | The six-step order is a recommendation over an open inventory of bases and components. OWL 2 DL has no position in that string |
| 3 Which Characters are Emoji | recorded | The property is encoded in 1.4.1. The counts are totals from the 18.0 files and charts |
| 4 Presentation Style | recorded | Selectors are encoded in 1.4.3. The rest is vendor guidance |
| 4.2 Emoji Locale Extension | recorded | The extension is CLDR |
| 4.3 Emoji Script Codes | recorded | The codes are CLDR |
| 5 Ordering and Grouping | recorded | Ordering for presentation follows CLDR and the charts |
| 6 Input | recorded | Keyboards and palettes are not the sequence grammar |
| 7 Searching | recorded | Annotations are CLDR strings, language by language |
| 8 Longer Term Solutions | recorded | Embedded graphics are outside the encoded sequences |
| Annex A | encoded | Six binary properties, closed. If Emoji is No, then Emoji_Presentation, Emoji_Modifier, and Emoji_Modifier_Base are No, so those three classes are subclasses of emoji character. Every emoji character is an emoji component or extended pictographic |
| A.1 Data Files | recorded | `emoji-data.txt`, `emoji-variation-sequences.txt`, `emoji-sequences.txt`, `emoji-zwj-sequences.txt`, and `emoji-test.txt` for Unicode 18.0.0 are the membership tables |
| Annex B | recorded | A well-formed flag sequence is encoded in 1.4.5. Which pairs are valid is the CLDR region-subtag list: idStatus regular, deprecated, or macroregion, and only UN and EU among macroregions |
| Annex C | not-applicable | The tag-sequence grammar is encoded in 1.4.5. The further fact is a numeric limit: the whole tag sequence, including base and end, is at most 32 code points |

The HTML uses lowercase shall and must. The extractor's RFC 2119 pass, which looks for uppercase keywords, finds no provision rows. `ontology/provisions.tsv` is empty. C1, C2, and C3 are still encoded, because the conformance section states them.
