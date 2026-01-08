package com.bridgelabz.oops.oopbannerapp;

import java.util.HashMap;
import java.util.Map;

public class OopsBannerApp {

	

	    public static void main(String[] args) {

	        Map<Character, CharacterPattern> characterMap = createCharacterMap();
	        String message = "OOPS";

	        int height = characterMap.get('O').getHeight();

	        for (int i = 0; i < height; i++) {
	            for (char ch : message.toCharArray()) {
	                System.out.print(characterMap.get(ch).getLine(i) + " ");
	            }
	            System.out.println();
	        }
	    }

	    private static Map<Character, CharacterPattern> createCharacterMap() {

	        Map<Character, CharacterPattern> map = new HashMap<>();

	        map.put('O', new CharacterPattern(new String[]{
	                "   ***    ",
	                " **   **  ",
	                "**     ** ",
	                "**     ** ",
	                "**     ** ",
	                " **   **  ",
	                "   ***    "
	        }));

	        map.put('P', new CharacterPattern(new String[]{
	                "******   ",
	                "**    ** ",
	                "**    ** ",
	                "******   ",
	                "**       ",
	                "**       ",
	                "**       "
	        }));

	        map.put('S', new CharacterPattern(new String[]{
	                " *****   ",
	                "**       ",
	                "**       ",
	                " *****   ",
	                "      ** ",
	                "      ** ",
	                " *****   "
	        }));

	        return map;
	    }
	}

	// Model class
	class CharacterPattern {

	    private final String[] pattern;

	    public CharacterPattern(String[] pattern) {
	        this.pattern = pattern;
	    }

	    public String getLine(int index) {
	        return pattern[index];
	    }

	    public int getHeight() {
	        return pattern.length;
	    }
	}
	

