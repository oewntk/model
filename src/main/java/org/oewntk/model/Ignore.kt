package org.oewntk.model

val IGNORED_SYNSET_RELATIONS = setOf(
    "hyponym",
    "instance_hyponym",

    "holonym",
    "holo_location",
    "holo_member",
    "holo_part",
    "holo_portion",
    "holo_substance",

    "is_entailed_by",
    "is_caused_by",
    "is_exemplified_by",
    "has_domain_region",
    "has_domain_topic",
)

val IGNORED_SENSE_RELATIONS = setOf(
    "has_domain_region",
    "has_domain_topic",
    "is_exemplified_by",

    "is_pertainym_of",
    "is_agent_of",
    "is_event_of",
)

val IGNORE_SYNSET_RELATIONS = IGNORED_SYNSET_RELATIONS.map { Relation(it) }.toSet()

val IGNORE_SENSE_RELATIONS = IGNORED_SENSE_RELATIONS.map { Relation(it) }.toSet()
