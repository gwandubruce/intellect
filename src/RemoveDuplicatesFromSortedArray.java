public class RemoveDuplicatesFromSortedArray {
    /*
    so you have a sorted array [a,b,b,b,b,b,c,d,d]
    have slow pointer at 0, and an ahead pointer at 1
    move the slow only when characters are different populating it with fast
    return length of new array
     */
    public int removeDuplicatesAndReturnLength(char [] dedup){
        int slow = 0;
        for(int ahead = 1; ahead < dedup.length ; ahead++ ){
            if(dedup[slow] != dedup[ahead]){
                slow++;
                dedup[slow] = dedup[ahead];
            }
        }
        return slow + 1;
    }

}
