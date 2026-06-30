package data;

public enum ArtifactSet {
    ADVENTURER, LUCKY_DOG, TRAVELING_DOCTOR, RESOLUTION_OF_SOJOURNER, TINY_MIRACLE, BERSERKER, INSTRUCTOR, THE_EXILE, DEFENDER_S_WILL, BRAVE_HEART, MARTIAL_ARTIST, GAMBLER, SCHOLAR, PRAYER_S_FOR_WISDOM, PRAYER_S_FOR_DESTINY, PRAYER_S_FOR_ILLUMINATION, PRAYER_S_TO_SPRINGTIME, GLADIATOR_S_FINALE, WANDERER_S_TROUPE, NOBLESSE_OBLIGE, BLOODSTAINED_CHIVALRY, MAIDEN_BELOVED, VIRIDESCENT_VENERER, ARCHAIC_PETRA, RETRACTION_BOLIDE, THUNDERSOOTHER, THUNDERING_FURY, LAVAWALKER, CRIMSON_WITCH_OF_FLAMES, BLIZZARD_STRAYER, HEART_OF_DEPTH, TENACITY_OF_THE_MILLELITH, PALE_FLAME, SHIMENAWA_S_REMINISCENCE, EMBLEM_OF_SEVERED_FATE, HUSK_OF_OPULENT_DREAMS, OCEAN_HUED_CLAM, VERMILLION_HEREAFTER, ECHOS_OF_AN_OFFERING, DEEPWOOD_MEMORIES, GILDED_DREAMS, DESERT_PAVILION_CHRONICLE, FLOWER_OF_PARADISE_LOST, NYMPH_S_DREAM, VOURUKASHA_S_GLOW, MARECHAUSSEE_HUNTER, GOLDEN_TROUPE, SONG_OF_DAYS_PAST, NIGHTTIME_WHISPERS_IN_THE_ECHOING_WOODS;

    public static ArtifactSet fromJSON(String value) {
        return switch (value) {
            case "Adventurer" -> ADVENTURER;
            case "LuckyDog" -> LUCKY_DOG;
            case "TravelingDoctor" -> TRAVELING_DOCTOR;
            case "ResolutionOfSojourner" -> RESOLUTION_OF_SOJOURNER;
            case "TinyMiracle" -> TINY_MIRACLE;
            case "Berserker" -> BERSERKER;
            case "Instructor" -> INSTRUCTOR;
            case "TheExile" -> THE_EXILE;
            case "DefendersWill" -> DEFENDER_S_WILL;
            case "BraveHeart" -> BRAVE_HEART;
            case "MartialArtist" -> MARTIAL_ARTIST;
            case "Gambler" -> GAMBLER;
            case "Scholar" -> SCHOLAR;
            case "PrayersForWisdom" -> PRAYER_S_FOR_WISDOM;
            case "PrayersForDestiny" -> PRAYER_S_FOR_DESTINY;
            case "PrayersForIllumination" -> PRAYER_S_FOR_ILLUMINATION;
            case "PrayersToSpringtime" -> PRAYER_S_TO_SPRINGTIME;
            case "GladiatorsFinale" -> GLADIATOR_S_FINALE;
            case "WanderersTroupe" -> WANDERER_S_TROUPE;
            case "NoblesseOblige" -> NOBLESSE_OBLIGE;
            case "BloodstainedChivalry" -> BLOODSTAINED_CHIVALRY;
            case "MaidenBeloved" -> MAIDEN_BELOVED;
            case "ViridescentVenerer" -> VIRIDESCENT_VENERER;
            case "ArchaicPetra" -> ARCHAIC_PETRA;
            case "RetracingBolide" -> RETRACTION_BOLIDE;
            case "Thundersoother" -> THUNDERSOOTHER;
            case "ThunderingFury" -> THUNDERING_FURY;
            case "Lavawalker" -> LAVAWALKER;
            case "CrimsonWitchOfFlames" -> CRIMSON_WITCH_OF_FLAMES;
            case "BlizzardStrayer" -> BLIZZARD_STRAYER;
            case "HeartOfDepth" -> HEART_OF_DEPTH;
            case "TenacityOfTheMillelith" -> TENACITY_OF_THE_MILLELITH;
            case "PaleFlame" -> PALE_FLAME;
            case "ShimenawasReminiscence" -> SHIMENAWA_S_REMINISCENCE;
            case "EmblemOfSeveredFate" -> EMBLEM_OF_SEVERED_FATE;
            case "HuskOfOpulentDreams" -> HUSK_OF_OPULENT_DREAMS;
            case "OceanHuedClam" -> OCEAN_HUED_CLAM;
            case "VermillionHereafter" -> VERMILLION_HEREAFTER;
            case "EchosOfAnOffering" -> ECHOS_OF_AN_OFFERING;
            case "DeepwoodMemories" -> DEEPWOOD_MEMORIES;
            case "GildedDreams" -> GILDED_DREAMS;
            case "DesertPavilionChronicle" -> DESERT_PAVILION_CHRONICLE;
            case "FlowerOfParadiseLost" -> FLOWER_OF_PARADISE_LOST;
            case "NymphsDream" -> NYMPH_S_DREAM;
            case "VourukashasGlow" -> VOURUKASHA_S_GLOW;
            case "MarechausseeHunter" -> MARECHAUSSEE_HUNTER;
            case "GoldenTroupe" -> GOLDEN_TROUPE;
            case "SongOfDaysPast" -> SONG_OF_DAYS_PAST;
            case "NighttimeWhispersInTheEchoingWoods" -> NIGHTTIME_WHISPERS_IN_THE_ECHOING_WOODS;
            default -> throw new IllegalStateException("Unexpected value: " + value);
        };
    }
}
