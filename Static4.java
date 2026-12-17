class ApplicationConfig {

    static String appName;
    static String version;
    static int maxUserSessions;

    static {
        appName = "Smart Application";
        version = "2.0";
        maxUserSessions = 100;
    }

    
    static void displayConfiguration() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum User Sessions: " + maxUserSessions);
    }

    
    static void checkVersion(String requestedVersion) {

        if (version.equals(requestedVersion)) {
            System.out.println(requestedVersion + " is supported.");
        } else {
            System.out.println(requestedVersion + " is not supported.");
        }
    }

    public static void main(String[] args) {

       
        displayConfiguration();

        System.out.println();

        checkVersion("2.0");
        checkVersion("3.0");
    }
}