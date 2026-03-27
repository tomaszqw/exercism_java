package pl.tomaszqw.exercism;

class Fighter {

    boolean isVulnerable() {
        return true;
    }

    int getDamagePoints(Fighter fighter) {
        return 1;
    }
}


class Warrior extends Fighter {
    private final static int DAMAGE_WITH_VULNERABLE = 10;
    private final static int DAMAGE_WITH_NON_VULNERABLE = 6;

    @Override
    public String toString() {
        return "Fighter is a Warrior";
    }

    @Override
    boolean isVulnerable() {
        return false;
    }

    @Override
    int getDamagePoints(Fighter fighter) {
        if (fighter.isVulnerable()) {
            return DAMAGE_WITH_VULNERABLE;
        }

        return DAMAGE_WITH_NON_VULNERABLE;
    }

}

class Wizard extends Fighter {
    private final static int DAMAGE_WITH_SPELL_PREPARED = 12;
    private final static int DAMAGE_WITHOUT_SPELL_PREPARED = 3;

    private boolean startedPreparedSpell;

    Wizard() {
        this.startedPreparedSpell = false;
    }

    @Override
    public String toString() {
        return "Fighter is a Wizard";
    }

    public void prepareSpell() {
        startedPreparedSpell = true;
    }

    @Override
    boolean isVulnerable() {
        return !startedPreparedSpell;
    }

    @Override
    int getDamagePoints(Fighter fighter) {
        return startedPreparedSpell ? DAMAGE_WITH_SPELL_PREPARED : DAMAGE_WITHOUT_SPELL_PREPARED;
    }

}