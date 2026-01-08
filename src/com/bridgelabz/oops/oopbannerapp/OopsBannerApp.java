package com.bridgelabz.oops.oopbannerapp;

public class OopsBannerApp {
	

	    static class CharacterPatternMap {
	        private char character;
	        private String[] pattern;

	        public CharacterPatternMap(char character, String[] pattern) {
	            this.character = character;
	            this.pattern = pattern;
	        }

	        public char getCharacter() {
	            return character;
	        }

	        public String[] getPattern() {
	            return pattern;
	        }
	    }

	    public static String[] getOPattern() {
	        return new String[]{
	                "   ***    ",
	                " **   **  ",
	                "**     ** ",
	                "**     ** ",
	                "**     ** ",
	                "**     ** ",
	                "**     ** ",
	                " **   **  ",
	                "   ***    "
	        };
	    }

	    public static String[] getPPattern() {
	        return new String[]{
	                "******    ",
	                "**    **  ",
	                "**     ** ",
	                "**    **  ",
	                "******    ",
	                "**        ",
	                "**        ",
	                "**        ",
	                "**        "
	        };
	    }

	    public static String[] getSPattern() {
	        return new String[]{
	                "    ***** ",
	                "  **      ",
	                "**        ",
	                "  **      ",
	                "    ***   ",
	                "      **  ",
	                "        **",
	                "      **  ",
	                " *****    "
	        };
	    }

	    public static CharacterPatternMap[] createCharacterPatternMaps() {
	        return new CharacterPatternMap[]{
	                new CharacterPatternMap('o', getOPattern()),
	                new CharacterPatternMap('p', getPPattern()),
	                new CharacterPatternMap('s', getSPattern())
	        };
	    }

	    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] maps) {
	        for (CharacterPatternMap map : maps) {
	            if (map.getCharacter() == ch) {
	                return map.getPattern();
	            }
	        }
	        return new String[]{
	                "          ",
	                "          ",
	                "          ",
	                "          ",
	                "          ",
	                "          ",
	                "          ",
	                "          ",
	                "          "
	        };
	    }

	    public static void printMessage(String message, CharacterPatternMap[] maps) {
	        char[] chars = message.toLowerCase().toCharArray();

	        for (int row = 0; row < 9; row++) {
	            for (char ch : chars) {
	                String[] pattern = getCharacterPattern(ch, maps);
	                System.out.print(pattern[row] + "  ");
	            }
	            System.out.println();
	        }
	    }

	    public static void main(String[] args) {
	        CharacterPatternMap[] charMaps = createCharacterPatternMaps();
	        printMessage("OOPS", charMaps);
	    }
	}


