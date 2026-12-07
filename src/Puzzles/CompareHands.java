package Puzzles;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
public class CompareHands {
    public static int stringComparison (String handOne, String handTwo){
        List<Letter> valueOfHandOne = valuesOfHand(handOne);
        List<Letter> valueOfHandTwo = valuesOfHand(handTwo);
        if(valueOfHandOne.isEmpty()|| valueOfHandTwo.isEmpty() || !unionValues(valueOfHandOne,valueOfHandTwo)) return -2;
        else{
            Letter maxInHandOne = letterMaxAppear(valueOfHandOne);
            Letter maxInHandTwo = letterMaxAppear(valueOfHandTwo);
        if(maxInHandOne.getSumOfNumberAppears() == 4 || maxInHandTwo.getSumOfNumberAppears() == 4){
            if(maxInHandOne.getSumOfNumberAppears() == 4 && maxInHandTwo.getSumOfNumberAppears() == 4)
                return Integer.compare(maxInHandOne.getNumber(), maxInHandTwo.getNumber());
            else return Integer.compare(maxInHandOne.getSumOfNumberAppears(), maxInHandTwo.getSumOfNumberAppears());
        }
        if(maxInHandOne.getSumOfNumberAppears() == 3 || maxInHandTwo.getSumOfNumberAppears() == 3){
            Letter handOneAppearTwo = letterWithTwoAppear(valueOfHandOne);
            Letter handTwoAppearTwo = letterWithTwoAppear(valueOfHandTwo);
            if((handOneAppearTwo.getSumOfNumberAppears()>0 && handTwoAppearTwo.getSumOfNumberAppears()>0) || (handOneAppearTwo.getSumOfNumberAppears()==0 && handTwoAppearTwo.getSumOfNumberAppears()==0) )
                return  Integer.compare(maxInHandOne.getNumber(),maxInHandTwo.getNumber());
            else return Integer.compare(handOneAppearTwo.getSumOfNumberAppears(),handTwoAppearTwo.getSumOfNumberAppears());
        }
        if(maxInHandOne.getSumOfNumberAppears() == 2 || maxInHandTwo.getSumOfNumberAppears() == 2){
            if(maxInHandOne.getSumOfNumberAppears() == 2 && maxInHandTwo.getSumOfNumberAppears() == 2) {
                Letter handOneAppearTwoTwice = letterWithTwoAppear(valueOfHandOne);
                Letter handTwoAppearTwoTwice = letterWithTwoAppear(valueOfHandTwo);
                //has another double in two hands
                if (handOneAppearTwoTwice.getSumOfNumberAppears() > 0 && handTwoAppearTwoTwice.getSumOfNumberAppears() > 0) {
                    if (Integer.compare(maxInHandOne.getNumber(), maxInHandTwo.getNumber()) == 0)
                        return Integer.compare(handOneAppearTwoTwice.getNumber(), handTwoAppearTwoTwice.getNumber());
                    else return Integer.compare(maxInHandOne.getNumber(), maxInHandTwo.getNumber());
                }
                // don't have another double in no one
                if (handOneAppearTwoTwice.getSumOfNumberAppears() == 0 && handTwoAppearTwoTwice.getSumOfNumberAppears() == 0)
                    return Integer.compare(maxInHandOne.getNumber(), maxInHandTwo.getNumber());
                // has another double in one hand
                else return Integer.compare(handOneAppearTwoTwice.getSumOfNumberAppears(),handTwoAppearTwoTwice.getNumber());
            }
            else return Integer.compare(maxInHandOne.getNumber(),maxInHandTwo.getNumber());
        }
        else {
            //has sequence in two hands or hasn't sequence
            if((hasSequence(valueOfHandOne) && hasSequence(valueOfHandTwo)) || (!hasSequence(valueOfHandOne) && !hasSequence(valueOfHandTwo)) )
              return Integer.compare(letterWithBigValue(valueOfHandOne).getNumber(),letterWithBigValue(valueOfHandTwo).getNumber());
            // has sequence in one hand
            else if(hasSequence(valueOfHandOne) && !hasSequence(valueOfHandTwo)) return 1;
            else return -1;

        }
        }
    }

    public static Letter letterMaxAppear (List<Letter> letters){
        Letter returnLetter = new Letter(0,0);
        for(Letter letter :letters){
            if(letter.getSumOfNumberAppears()> returnLetter.getSumOfNumberAppears() ||
                    (letter.getSumOfNumberAppears()== returnLetter.getSumOfNumberAppears() && letter.getNumber()>returnLetter.getNumber())){
                returnLetter = letter;
            }
        }
        return returnLetter;
    }

    public static Letter letterWithBigValue (List<Letter> letters){
        Letter returnLetter = new Letter(0,0);
        for(Letter letter :letters){
            if(letter.getNumber()> returnLetter.getNumber()){
                returnLetter = letter;
            }
        }
        return returnLetter;
    }

    public static Letter letterWithTwoAppear (List<Letter> letters){
        Letter returnLetter = new Letter(0,0);
        for(Letter letter :letters){
            if(letter.getSumOfNumberAppears()==2 && letter.getNumber()!= letterMaxAppear(letters).getNumber()){
                returnLetter = letter;
            }
        }
        return returnLetter;
    }

    public static boolean hasSequence (List<Letter> letters){
        letters.sort(Comparator.comparing(Letter::getNumber));
        for(int i=0; i<letters.size()-1;i++){
            if(letters.get(i+1).getNumber()-letters.get(i).getNumber()!= 1) return false;
        }
        return true;
    }

    public static boolean validSameOfCards (List<Letter> unionList){
        for(Letter letter: unionList){
            if(letter.getSumOfNumberAppears()>4) return false;
        }
        return true;
    }

    public static boolean unionValues (List<Letter> first, List<Letter> second){
        List<Letter> returnList = new ArrayList<>(first);
        for(Letter letter:second) {
            boolean appeared = false;
            for (Letter letter1 : returnList) {
                if (letter.getNumber() == letter1.getNumber()) {
                    letter1.setSumOfNumberAppears(letter1.getSumOfNumberAppears() + letter.getSumOfNumberAppears());
                    appeared = true;
                    break;
                }
            }
            if (!appeared) returnList.add(letter);
        }
        return validSameOfCards(returnList);
    }

    public static List<Letter> valuesOfHand (String hand){
        List <Letter> letters = new ArrayList<>();
        //check if has no valid hand (length less or more from five)
        if(hand.length()==5){
         for(int i=0; i<hand.length(); i++){
           int currentValueOfLetter =  switchLetterToValue(hand.charAt(i));
           //check if has no valid value of card
           if(currentValueOfLetter ==-1) return new ArrayList<>();
           else{
           if(letters.isEmpty()) {
               Letter letter = new Letter(currentValueOfLetter,1);
               letters.add(letter);
           }
           else{
               boolean appeared = false;
               for(Letter letter:letters){
                   if(letter.getNumber()==currentValueOfLetter) {
                       letter.setSumOfNumberAppears(letter.getSumOfNumberAppears()+1);
                       appeared =true;
                       break;
                   }
               }
               if(!appeared) {
                   Letter letter = new Letter(currentValueOfLetter,1);
                   letters.add(letter);
               }
           }
        }
         }
        }
        return letters;
    }

    public static int switchLetterToValue (char letter){
        switch (letter){
            case '1':
                return 1;
            case '2':
                return 2;
            case '3':
                return 3;
            case '4':
                return 4;
            case '5':
                return 5;
            case '6':
               return 6;
            case '7':
               return 7;
            case '8':
                return 8;
            case '9':
                return 9;
            case '0':
                return 10;
            case 'j':
                return 11;
            case 'q':
                return 12;
            case 'k':
                return 13;
            case 'a':
                return 14;
        }
        return -1;
    }

    public static void main(String[] args) {
        String handOne = "1kkk1";
        String handTwo = "a2aa2";
        System.out.println(stringComparison(handOne,handTwo));
    }
}
