class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);

        int i = 0;
        int j = people.length-1;
        int boatCount = 0;
        while(i <= j){
            int weight = people[i] + people[j];
            if(weight <= limit){
                i++;
                
            }
            j--;
            boatCount++;
        }
        return boatCount;
    }
}