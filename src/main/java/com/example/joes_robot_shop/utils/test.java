package com.example.joes_robot_shop.utils;

import com.example.joes_robot_shop.entity.CategoryEnum;
import com.example.joes_robot_shop.service.CartProductServiceImpl;

import java.util.*;
import java.util.stream.Collectors;

public class test {
    public void setZeroes(int[][] matrix) {
        int colLenght = matrix.length;
        int lineLenght = matrix[0].length;
        int[] zeros = new int[lineLenght];
        Map<Integer, Integer> coordonnes = new HashMap<>();
        for (int i=0; i<colLenght; i++){
            for (int j = 0; j < lineLenght; j++) {
                if (matrix[i][j] == 0){
                    coordonnes.put(i,j);
                }
            }
        }
    }

    public static int minMoves(String[] classroom, int energy) {
        int actualEnergy = energy;
        String[][] classgrid = new String[classroom.length][classroom[0].length()];
        int startabs= 0;
        int startord= 0;
        int garbageNumber = 0;
        int moves = 0;
        for(int j=0; j<classroom.length; j++){
            for(int i=0; i< classroom.length; i++){
                String s = classroom[j].split("")[i];
                classgrid[i][j] = s;
                if (s.equals("S")){
                    startabs = i;
                    startord= j;
                } else if (s.equals("L")) {
                    garbageNumber++;
                }
            }
        }
        System.out.println(Arrays.deepToString(classgrid));
        int[] actualpos = {startabs,startord};
        do{
            String movementabs = classgrid[actualpos[0]][actualpos[1]+1];
            String movementord = classgrid[actualpos[0]+1][actualpos[1]];
            if (!movementabs.equals("X")){
                if (movementabs.equals("L")){
                    garbageNumber--;
                }
                actualEnergy--;
                moves++;
                actualpos = new int[]{actualpos[0], actualpos[1]+1};

            }
            else if ((!movementord.equals("X"))) {
                if (movementord.equals("L")){
                    garbageNumber--;
                }
                actualEnergy--;
                moves++;
                actualpos = new int[]{actualpos[0]+1, actualpos[1]};
            }
            else{
                break;
            }
        }while(actualEnergy>0 && garbageNumber>0);
        if(garbageNumber>0){
            return -1;
        }
        return moves;
    }

    public static int firstStableIndex(int[] nums, int k) {
        int[] icores = new int[nums.length];
        int response = -1;
        int minIcore = 1000000000;
        for(int i=0; i<nums.length; i++){
            int max = nums[0];
            for(int index1=0;index1<=i;index1++){

                if (nums[index1]>max){
                    max=nums[index1];
                }
            }
            int min = nums[i];
            for(int index2=i;index2<nums.length;index2++){

                if (nums[index2]<min){
                    min=nums[index2];
                }
            }
            icores[i]=max-min;
            if (max-min<minIcore){
                minIcore = max-min;
                response = i;
            }
        }
        if (minIcore<=k ){
            return response;
        }else {
            return -1;
        }



    }

    class Possibilites{
        int odd ;
        int even;

        public Possibilites(int odd, int even) {
            this.odd = odd;
            this.even = even;
        }

        public int getOdd() {
            return odd;
        }

        public void setOdd(int odd) {
            this.odd = odd;
        }

        public int getEven() {
            return even;
        }

        public void setEven(int even) {
            this.even = even;
        }

        public Possibilites() {
            this.odd = 0;
            this.even = 0;
        }
    }

    public boolean uniformArray(int[] nums1) {
        int t = nums1.length;
        Possibilites[] nums2 = new Possibilites[nums1.length];

        int num2= nums1[0];
        Possibilites possibilites;
        for (int i = 0; i < t; i++) {

            boolean oddCheck= false;
            boolean evenCheck= false;
            possibilites = new Possibilites();

            if (nums1[i]%2 ==0){
                possibilites.setEven(nums1[i]);
//                nums2[i].even = nums1[i];
                evenCheck = true;
            }
            else {
//                nums2[i].odd = nums1[i];
                possibilites.setOdd(nums1[i]);
                oddCheck = true;
            }
            for (int j = 0; j < t; j++) {
                if (j!= i && nums1[i] - nums1[j] >= 1){
                    if (nums1[j]-nums1[i]%2 ==0 && !evenCheck){
//                        nums2[i].even = nums1[i];
                        possibilites.setEven(nums1[j]-nums1[i]);
                        evenCheck = true;
                    }
                    else if (nums1[j]-nums1[i]%2 !=0 && !oddCheck){
//                        nums2[i].odd = nums1[i];
                        possibilites.setOdd(nums1[j]-nums1[i]);
                        oddCheck = true;
                    }
                }
                if (evenCheck && oddCheck){
                    nums2[i] = possibilites;
                    break;
                }

            }
            nums2[i] = possibilites;
        }

        boolean allOdd = true;
        boolean allEven = true;

        for (int i = 0; i < t; i++) {
            if (nums2[i].getOdd() ==0){
                allOdd = false;
            }
            if (nums2[i].getEven() == 0){
                allEven = false;
            }
            if (!allEven && !allOdd){
                return false;
            }
        }

        return true;






    }

    public static String reverseWords(String s) {
        String[] words = s.split(" ");
        String result= "";
        String inversed = "";

        for (String word: words){
            int taille = word.length();
            inversed = "";
            for (int i = taille-1; i >= 0; i--) {
                inversed = inversed + word.charAt(i);
            }
            result += inversed + " ";
        }
       result = result.strip();
        return result;
    }

    public static boolean validPalindrome(String s) {
        boolean palindrome = true;
        for (int i = 0; i < s.length()/2; i++) {
            if (s.charAt(i) != s.charAt(s.length()-1-i)){
                palindrome = false;
                break;
            }
        }
        if (palindrome){
            return true;
        }
        else {
            String newWord ;
                for (int i = 0; i < s.length(); i++) {
                    if (i==0){
                        newWord = s.substring(1);
                    } else if (i==s.length() -1) {
                        newWord = s.substring(0,s.length()-1);
                    } else {
                        newWord = s.substring(0,i)+s.substring(i+1);

                    }
                    newWord = newWord.strip();
                    palindrome = true;
                    for (int j = 0; j < newWord.length()/2; j++) {
                        if (newWord.charAt(j) != newWord.charAt(newWord.length()-1-j)){
                            palindrome = false;
                            break;
                        }
                    }
                    if (palindrome){
                        return true;
                    }
                }
            return false;
        }

    }

    public static String frequencySort(String s) {
        Map<Character,Integer> count = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (count.containsKey(s.charAt(i))){
                int temp = count.get(s.charAt(i));
                count.put(s.charAt(i), temp+1);
            }
            else {
                count.put(s.charAt(i), 1);
            }
        }
       List<Integer> numbers = count.values().stream().sorted(Comparator.reverseOrder()).toList();
        StringBuilder result = new StringBuilder();
        for(int i : numbers){
            for (char c : count.keySet()){
                if (count.get(c) == i){
                    result.repeat(c,i);
                    count.remove(c);
                    break;
                }
            }
        }

        return result.toString();
    }

    public static String reverseOnlyLetters(String s) {
        StringBuilder newWord = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i)>='a' && s.charAt(i)<='z' || s.charAt(i)>='A' && s.charAt(i)<='Z' || s.charAt(i)>='1' && s.charAt(i)<='9'){
                newWord.append(s.charAt(i));
            }

        }
        newWord.reverse();

        for (int i = 0; i < s.length(); i++) {
            if (!(s.charAt(i)>='a' && s.charAt(i)<='z' || s.charAt(i)>='A' && s.charAt(i)<='Z' || s.charAt(i)>='1' && s.charAt(i)<='2')){
                newWord.insert(i,s.charAt(i));
            }

        }

        return newWord.toString();
    }

    public static double reverse(int x) {

        String s = String.valueOf(Math.abs(x));
        StringBuilder temp = new StringBuilder(s);
        temp.reverse();
        int result = Integer.parseInt(String.valueOf(temp));
        if (x<0){
            return result * -1;
        }
        return Math.pow(2,31);
    }

    public static String toGoatLatin(String sentence) {
        String[] words = sentence.split(" ");
        List<Character> vowels = Arrays.asList('a', 'e', 'i', 'o', 'u');
        StringBuilder temp;
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            temp = new StringBuilder(words[i]);
            if (vowels.contains(words[i].toLowerCase().charAt(0))){
                temp.append("ma");
            }
            else {
                temp.append(words[i].charAt(0));
                temp.deleteCharAt(0);
                temp.append("ma");
            }
            temp.repeat('a',i+1);
            result.append(temp).append(" ");
        }
        return result.toString().strip();
    }

    public static int sumSquare(int number){
        int result = 0;
        do {
            result = result + ((number%10) * (number%10));
            number = number / 10;
            if (number >= 1 && number <= 9){
                result = result + ((number%10) * (number%10));
            }
        } while (number / 10 >= 1);

        return result;

    }

    public static boolean isHappy(int n) {
        List<Integer> cache = new ArrayList<>();
        while (n != 1){
            n = sumSquare(n);
            if (cache.contains(n)){
                return false;
            }
            cache.add(n);
        }
        return true;
    }

    public static boolean isIsomorphic(String s, String t) {

//        Map<Character, Integer> countS = new HashMap<>();
//        Map<Character, Integer> countT = new HashMap<>();
//        for (int i = 0; i < s.length(); i++) {
//            countS.put(s.charAt(i),countS.getOrDefault(s.charAt(i),0)+1);
//            countT.put(t.charAt(i),countT.getOrDefault(t.charAt(i),0)+1);
//        }
////        boolean resul/t =  true;
//
//        for (int i = 0; i < s.length(); i++) {
//            if (!Objects.equals(countS.get(s.charAt(i)), countT.get(t.charAt(i)))){
//                return false;
//            }
//        }
//        return true;

        Map<Character,Character> link = new HashMap<>();
        Map<Character,Character> inverseLink = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            Character tempS = s.charAt(i);
            Character tempT = t.charAt(i);
            if (link.containsKey(tempS)){
                if (!(link.get(tempS).equals(tempT)) ){
                    return false;
                }
            }
            if (inverseLink.containsKey(tempT)){
                if (!(inverseLink.get(tempT).equals(tempS)) ){
                    return false;
                }
            }
            link.put(tempS,tempT);
            inverseLink.put(tempT,tempS);
        }




        return true;


        }

    public static int findJudge(int n, int[][] trust) {
        Map<Integer,Integer> trustedCount = new HashMap<>();
        // Compter le nombre de fois que chacun a la confiance
        for (int i = 0; i < trust.length; i++) {
            trustedCount.put(trust[i][1], trustedCount.getOrDefault(trust[i][1],0)+1);
        }
        // On ressort les juges potentiels (personne qui ont la confiance de tt le monde sauf lui )
        List<Integer> potentialJudges = new ArrayList<>();
//        for (int i = 0; i < n; i++) {
//            potentialJudges.add(i+1);
//        }
        for (int potentialJudge: trustedCount.keySet()){
            if (trustedCount.get(potentialJudge) == n - 1){
                potentialJudges.add(potentialJudge);
            }
        }
        // Verification du fait que les potentiels juges n'ait confiance en personne
        for (int i = 0; i < trust.length; i++) {
            if (potentialJudges.contains(trust[i][0])){
                potentialJudges.remove((Integer) trust[i][0]);
            }
        }

        // Si plus de 1 juge potentiel restant, on ne peut pas l'identifier
        if (potentialJudges.size()!= 1){
            return -1;
        }
        else {
            return potentialJudges.getFirst();
        }


    }
    public static int  maxScore(String s) {
        int max = 0;
        int wordLength = s.length();
        for (int i = 1; i < s.length(); i++) {
            String leftSubs =s.substring(0,i);
            String rightSubs =s.substring(i,wordLength);
            int score = countOccurences(leftSubs,'0')+countOccurences(rightSubs,'1');
            if (max < score) max = score;
        }

        return max;
    }

    public static int countOccurences(String s, char c){
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c){
                result++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
//        System.out.println( CategoryEnum.ARMS);
//        System.out.println(CartProductServiceImpl.class.getName());
//        System.out.println(Arrays.toString("abc".split("")));
//        String[] classroom = {"LS", "RL"};
//        int a = minMoves(classroom,2);
//        int[] nums = {6,1,4};
//        int response = firstStableIndex(nums,5);
//        System.out.println(response);
        String s = "aa--cb/bbb";
        int[][] trust = new int[][]{{1, 2}};
//        boolean b = validPalindrome(s);
        System.out.println(maxScore("1111"));

    }
}
