/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
     
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
       int lr = 1;
       Queue<TreeNode> queue = new ArrayDeque<>();
       List<List<Integer>> ans = new ArrayList<>();
       if(root != null)
          queue.offer(root);

        while(!queue.isEmpty()){
            
         
            int lvlSize = queue.size();
            
          Integer[] arr = new Integer[lvlSize];
            int first = 0;
            int last = lvlSize - 1;
                 //System.out.println("lvlSize " + lvlSize);
            while(lvlSize-- > 0){

               // System.out.println("lvlSize 1 " + lvlSize);
                TreeNode node = queue.peek();
                queue.poll();
            // list.add(node.val);

            
               
                if(node.left != null)
                queue.offer(node.left);
                if(node.right != null)
                queue.offer(node.right);

                if(lr == 1 ){
                    arr[first] = node.val;
                    first++;

                }else{
                  
                   arr[last] = node.val;
                    last--;
                }
               
            
                  
            }
            lr = 1-lr;
            ans.add(Arrays.asList(arr));

        }

        return ans;
        
    }
}