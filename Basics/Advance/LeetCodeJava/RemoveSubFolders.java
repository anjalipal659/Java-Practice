package LeetCodeJava;

import java.util.*;

public class RemoveSubFolders {
    public static List<String> removeSubfolders(String[] folder) {
        Arrays.sort(folder);

        List<String> result = new ArrayList<>();

        for (String path : folder) {
            if (result.isEmpty()) {
                result.add(path);
                continue;
            }

            String parent = result.get(result.size() - 1);

            if (!path.startsWith(parent + "/")) {
                result.add(path);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String[] folders = {
            "/a", "/a/b", "/c/d", "/c/d/e", "/c/f"
        };

        System.out.println(removeSubfolders(folders));
    }
}
