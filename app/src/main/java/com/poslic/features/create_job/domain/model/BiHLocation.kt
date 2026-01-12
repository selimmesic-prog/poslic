package com.poslic.features.create_job.domain.model

import androidx.annotation.StringRes
import com.poslic.R

/**
 * BiH administrative entities (Federation, RS, Brčko District).
 */
enum class BiHEntity(@StringRes val titleResId: Int) {
    FEDERATION(R.string.entity_federation),
    REPUBLIKA_SRPSKA(R.string.entity_rs),
    BRCKO_DISTRICT(R.string.entity_brcko)
}

/**
 * Federation cantons.
 */
enum class FederationCanton(@StringRes val titleResId: Int) {
    SARAJEVO(R.string.canton_sarajevo),
    TUZLA(R.string.canton_tuzla),
    ZENICA_DOBOJ(R.string.canton_zenica_doboj),
    HERZEGOVINA_NERETVA(R.string.canton_herzegovina_neretva),
    CENTRAL_BOSNIA(R.string.canton_central_bosnia),
    UNA_SANA(R.string.canton_una_sana),
    BOSNIAN_PODRINJE(R.string.canton_bosnian_podrinje),
    POSAVINA(R.string.canton_posavina),
    WEST_HERZEGOVINA(R.string.canton_west_herzegovina),
    CANTON_10(R.string.canton_10)
}

/**
 * RS regions.
 */
enum class RSRegion(@StringRes val titleResId: Int) {
    BANJA_LUKA(R.string.region_banja_luka),
    BIJELJINA(R.string.region_bijeljina),
    DOBOJ(R.string.region_doboj),
    EAST_SARAJEVO(R.string.region_east_sarajevo),
    PRIJEDOR(R.string.region_prijedor),
    TREBINJE(R.string.region_trebinje)
}

/**
 * Selected location in BiH.
 */
data class BiHLocationSelection(
    val entity: BiHEntity? = null,
    val canton: FederationCanton? = null,
    val region: RSRegion? = null,
    val municipality: String = ""
) {
    fun toDisplayString(): String {
        val parts = mutableListOf<String>()
        municipality.takeIf { it.isNotBlank() }?.let { parts.add(it) }
        return parts.joinToString(", ")
    }

    fun isComplete(): Boolean {
        return entity != null && municipality.isNotBlank()
    }
}

/**
 * All municipalities in BiH organized by canton/region.
 */
object BiHMunicipalities {
    // ============ FEDERACIJA BIH - KANTONI ============

    // Kanton Sarajevo
    val sarajevoMunicipalities = listOf(
        "Centar", "Hadžići", "Ilidža", "Ilijaš", "Novi Grad",
        "Novo Sarajevo", "Stari Grad", "Trnovo", "Vogošća"
    )

    // Tuzlanski kanton
    val tuzlaMunicipalities = listOf(
        "Banovići", "Čelić", "Doboj-Istok", "Gračanica", "Gradačac",
        "Kalesija", "Kladanj", "Lukavac", "Sapna", "Srebrenik",
        "Teočak", "Tuzla", "Živinice"
    )

    // Zeničko-dobojski kanton
    val zenicaMunicipalities = listOf(
        "Breza", "Doboj-Jug", "Kakanj", "Maglaj", "Olovo",
        "Tešanj", "Usora", "Vareš", "Visoko", "Zavidovići",
        "Zenica", "Žepče"
    )

    // Hercegovačko-neretvanski kanton
    val hercegovinaNeretvaМunicipalities = listOf(
        "Čapljina", "Čitluk", "Jablanica", "Konjic", "Mostar",
        "Neum", "Prozor-Rama", "Ravno", "Stolac"
    )

    // Unsko-sanski kanton
    val unaSanaMunicipalities = listOf(
        "Bihać", "Bosanska Krupa", "Bosanski Petrovac", "Bužim",
        "Cazin", "Ključ", "Sanski Most", "Velika Kladuša"
    )

    // Srednjobosanski kanton
    val centralBosniaMunicipalities = listOf(
        "Bugojno", "Busovača", "Dobretići", "Donji Vakuf", "Fojnica",
        "Gornji Vakuf-Uskoplje", "Jajce", "Kiseljak", "Kreševo",
        "Novi Travnik", "Travnik", "Vitez"
    )

    // Bosansko-podrinjski kanton
    val bosnianPodrinjeMunicipalities = listOf(
        "Foča-Ustikolina", "Goražde", "Pale-Prača"
    )

    // Posavski kanton
    val posavinaMunicipalities = listOf(
        "Domaljevac-Šamac", "Odžak", "Orašje"
    )

    // Zapadnohercegovački kanton
    val westHerzegovinaMunicipalities = listOf(
        "Grude", "Ljubuški", "Posušje", "Široki Brijeg"
    )

    // Kanton 10 (Livanjski kanton)
    val canton10Municipalities = listOf(
        "Bosansko Grahovo", "Drvar", "Glamoč", "Kupres", "Livno", "Tomislavgrad"
    )

    // ============ REPUBLIKA SRPSKA - REGIJE ============

    // Banjalučka regija
    val banjaLukaMunicipalities = listOf(
        "Banja Luka", "Čelinac", "Gradiška", "Kneževo", "Kotor Varoš",
        "Laktaši", "Mrkonjić Grad", "Prnjavor", "Srbac", "Šipovo"
    )

    // Prijedorska regija
    val prijedorMunicipalities = listOf(
        "Kostajnica", "Kozarska Dubica", "Krupa na Uni", "Novi Grad",
        "Oštra Luka", "Prijedor", "Ribnik"
    )

    // Dobojska regija
    val dobojMunicipalities = listOf(
        "Brod", "Derventa", "Doboj", "Modriča", "Petrovo",
        "Šamac", "Teslić", "Vukosavlje"
    )

    // Bijeljinska regija
    val bijeljinaMunicipalities = listOf(
        "Bijeljina", "Lopare", "Osmaci", "Šekovići", "Ugljevik", "Zvornik"
    )

    // Istočnosarajevska regija
    val eastSarajevoMunicipalities = listOf(
        "Bratunac", "Han Pijesak", "Istočna Ilidža", "Istočni Stari Grad",
        "Istočno Novo Sarajevo", "Milići", "Pale", "Rogatica",
        "Sokolac", "Srebrenica", "Vlasenica"
    )

    // Trebinjska regija
    val trebinjeMunicipalities = listOf(
        "Berkovići", "Bileća", "Čajniče", "Foča", "Gacko",
        "Kalinovik", "Ljubinje", "Nevesinje", "Rudo", "Trebinje", "Višegrad"
    )

    // ============ BRČKO DISTRIKT ============
    val brckoMunicipalities = listOf("Brčko")

    fun getMunicipalitiesForCanton(canton: FederationCanton): List<String> {
        return when (canton) {
            FederationCanton.SARAJEVO -> sarajevoMunicipalities
            FederationCanton.TUZLA -> tuzlaMunicipalities
            FederationCanton.ZENICA_DOBOJ -> zenicaMunicipalities
            FederationCanton.HERZEGOVINA_NERETVA -> hercegovinaNeretvaМunicipalities
            FederationCanton.UNA_SANA -> unaSanaMunicipalities
            FederationCanton.CENTRAL_BOSNIA -> centralBosniaMunicipalities
            FederationCanton.BOSNIAN_PODRINJE -> bosnianPodrinjeMunicipalities
            FederationCanton.POSAVINA -> posavinaMunicipalities
            FederationCanton.WEST_HERZEGOVINA -> westHerzegovinaMunicipalities
            FederationCanton.CANTON_10 -> canton10Municipalities
        }
    }

    fun getMunicipalitiesForRegion(region: RSRegion): List<String> {
        return when (region) {
            RSRegion.BANJA_LUKA -> banjaLukaMunicipalities
            RSRegion.PRIJEDOR -> prijedorMunicipalities
            RSRegion.DOBOJ -> dobojMunicipalities
            RSRegion.BIJELJINA -> bijeljinaMunicipalities
            RSRegion.EAST_SARAJEVO -> eastSarajevoMunicipalities
            RSRegion.TREBINJE -> trebinjeMunicipalities
        }
    }

    fun getMunicipalitiesForBrcko(): List<String> = brckoMunicipalities
}
