package pl.tomaszqw.exercism;

public class AnnalynsInfiltration {
    public static boolean canFastAttack(boolean knightIsAwake) {
        return !knightIsAwake;
    }

    public static boolean canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake) {
        return (knightIsAwake || archerIsAwake || prisonerIsAwake);
    }

    public static boolean canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake) {
        return (!archerIsAwake && prisonerIsAwake);
    }

    public static boolean canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake, boolean petDogIsPresent) {
        boolean canUseDog = petDogIsPresent && !archerIsAwake;
        boolean canSneakIn = !petDogIsPresent
                && prisonerIsAwake
                && !knightIsAwake
                && !archerIsAwake;

        return canUseDog || canSneakIn;
    }
}
