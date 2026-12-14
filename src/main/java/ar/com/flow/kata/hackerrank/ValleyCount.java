package ar.com.flow.kata.hackerrank;

public class ValleyCount {
    public static int countingValleys(int steps, String path) {
        char firstStep = path.charAt(0);
        int currentLevel = updateLevel(0, firstStep);
        int previousLevel = currentLevel;
        int valleyCount = 0;
        char[] splitPath = path.toCharArray();
        for (int i = 1; i < splitPath.length; i++) {
            char step = splitPath[i];
            currentLevel = updateLevel(currentLevel, step);
            if (isBelowSeaLevel(previousLevel) && isAscending(step) && isAtSeaLevel(currentLevel)) {
                valleyCount++;
            }
            previousLevel = currentLevel;
        }
        return valleyCount;
    }

    private static int updateLevel(int currentLevel, char step) {
        if (step == 'U') {
            return currentLevel + 1;
        } else {
            return currentLevel - 1;
        }
    }

    private static boolean isAtSeaLevel(int currentLevel) {
        return currentLevel == 0;
    }

    private static boolean isBelowSeaLevel(int level) {
        return level < 0;
    }

    private static boolean isAscending(char step) {
        return step == 'U';
    }
}
