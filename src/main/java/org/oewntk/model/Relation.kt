package org.oewntk.model

import java.io.Serializable

/**
 * Relation
 */
@kotlinx.serialization.Serializable
@JvmInline
value class Relation(val id: String) : Comparable<Relation>, Serializable {
    init {
        require(relationRegex.matches(id)) { "Invalid Relation: '$id'" }
    }

    override fun toString(): String = id
    override fun compareTo(other: Relation): Int = id.compareTo(other.id)

    companion object {

        val SYNSET_RELATIONS = arrayOf(
            "hypernym", "hyponym",
            "instance_hypernym", "instance_hyponym",
            "meronym", "holonym",
            "mero_location", "holo_location",
            "mero_member", "holo_member",
            "mero_part", "holo_part",
            "mero_portion", "holo_portion",
            "mero_substance", "holo_substance",
            "causes", "is_caused_by",
            "entails", "is_entailed_by",
            "exemplifies", "is_exemplified_by",
            "domain_topic", "has_domain_topic",
            "domain_region", "has_domain_region",
            "attribute",
            "similar",
            "also",
            "verb_group", // wn31 (now similar)
        )

        // - hypernym
        // - instance_hypernym
        // - meronym
        // - mero_location
        // - mero_member
        // - mero_part
        // - mero_portion
        // - mero_substance
        // - causes
        // - entails
        // - domain_region
        // - domain_topic
        // - exemplifies
        // - attribute
        // - similar
        // - also
        // - other

        // - hyponym
        // - instance_hyponym
        // - holonym
        // - holo_location
        // - holo_member
        // - holo_part
        // - holo_portion
        // - holo_substance
        // - is_caused_by
        // - is_entailed_by
        // - has_domain_region
        // - has_domain_topic
        // - is_exemplified_by

        val INVERSE_SYNSET_RELATIONS = mapOf(
            "hypernym" to "hyponym",
            "instance_hypernym" to "instance_hyponym",
            "mero_location" to "holo_location",
            "mero_member" to "holo_member",
            "mero_part" to "holo_part",
            "mero_portion" to "holo_portion",
            "mero_substance" to "holo_substance",
            "causes" to "is_caused_by",
            "entails" to "is_entailed_by",
            "exemplifies" to "is_exemplified_by",
            "domain_region" to "has_domain_region",
            "domain_topic" to "has_domain_topic",

            "hyponym" to "hypernym",
            "instance_hyponym" to "instance_hypernym",
            "holo_location" to "mero_location",
            "holo_member" to "mero_member",
            "holo_part" to "mero_part",
            "holo_portion" to "mero_portion",
            "holo_substance" to "mero_substance",
            "is_caused_by" to "causes",
            "is_entailed_by" to "entails",
            "is_exemplified_by" to "exemplifies",
            "has_domain_region" to "has_domain_region",
            "has_domain_topic" to "domain_topic",

            "similar" to "similar",
            "also" to "also",
        )

        val SENSE_RELATIONS = arrayOf(
            "antonym",
            "similar",
            "exemplifies", "is_exemplified_by",
            "derivation",
            "pertainym", "is_pertainym_of",
            "participle",
            "also",
            "domain_region", "has_domain_region",
            "domain_topic", "has_domain_topic",
            "collocation",
            "other",

            "agent", "is_agent_of",
            "material",
            "event", "is_event_of",
            "instrument",
            "location",
            "by_means_of",
            "undergoer",
            "property",
            "result",
            "state",
            "uses",
            "destination",
            "body_part",
            "vehicle",
        )

        /**
         * Keys are present in the source file(s)
         * Values are inverse relations and can be built in the word net
         */
        val INVERSE_SENSE_RELATIONS = mapOf(
            "exemplifies" to "is_exemplified_by",
            "domain_topic" to "has_domain_topic",
            "domain_region" to "has_domain_region",
            "agent" to "is_agent_of",
            "event" to "is_event_of",

            "is_exemplified_by" to "exemplifies",
            "has_domain_topic" to "domain_topic",
            "has_domain_region" to "domain_region",
            "is_agent_of" to "agent",
            "is_event_of" to "event",

            "antonym" to "antonym",
            "similar" to "similar",
            "also" to "also",
            "collocation" to "collocation",
            "derivation" to "derivation",
            "pertainym" to "is_pertainym_of",
            "is_pertainym_of" to "pertainym",
        )

        val RELATION_RE = (SYNSET_RELATIONS + SENSE_RELATIONS)
            .distinct()
            .joinToString(separator = "|", prefix = "(", postfix = ")")

        val relationRegex = "^$RELATION_RE$".toRegex()

        fun String.isRelation(): Boolean = relationRegex.matches(this)

    }
}