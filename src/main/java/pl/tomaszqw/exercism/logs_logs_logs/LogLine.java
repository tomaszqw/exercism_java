package pl.tomaszqw.exercism.logs_logs_logs;

public class LogLine {

    private String logLine;

    public LogLine(String logLine) {
        this.logLine = logLine;
    }

    public LogLevel getLogLevel() {
        return LogLevel.getLogLevelNameByShortName(getLogLevelShortName());
    }

    public String getOutputForShortLog() {
        return getLogLevel().getLevelCode() + ":" + getLogMessage();
    }

    private String getLogLevelShortName() {
        return logLine.substring(1, logLine.indexOf(']'));
    }

    private String getLogMessage() {
        return logLine.substring(logLine.indexOf(':') + 1).trim();
    }
}
