// Declare an Array of type char* and initialize it with a few strings (hardcoded). Display the strings which are duplicated in that array. (Hint: use strcmp())

class DuplicateStrings {
    public static void main(String[] args) {
        String[] arr = {"apple", "banana", "orange", "apple", "mango", "banana", "grape"};
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i].equals(arr[j])) {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}
