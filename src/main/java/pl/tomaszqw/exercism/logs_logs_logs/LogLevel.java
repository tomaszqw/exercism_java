package pl.tomaszqw.exercism.logs_logs_logs;

public enum LogLevel {
    UNKNOWN("", 0),
    TRACE("TRC", 1),
    DEBUG("DBG", 2),
    INFO("INF", 4),
    WARNING("WRN", 5),
    ERROR("ERR", 6),
    FATAL("FTL", 42);

    private final String shortName;
    private final int levelCode;

    LogLevel(String shortName, int levelCode) {
        this.shortName = shortName;
        this.levelCode = levelCode;
    }

    public String getShortName() {
        return shortName;
    }

    public int getLevelCode() {
        return levelCode;
    }

    public static LogLevel getLogLevelNameByShortName(String shortName) {
        for (LogLevel logLevel : values()) {
            if (logLevel.shortName.equals(shortName)) {
                return logLevel;
            }
        }
        return LogLevel.UNKNOWN;
    }

}
