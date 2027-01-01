/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

     public String serialize(TreeNode root) {
    	Queue<TreeNode> queue = new LinkedList<>();
    	String ans = "";
    	if(root == null) {
    		return ans;
    	}
    	
    	queue.offer(root);
    	while(!queue.isEmpty()) {
    		int lvlSize = queue.size();
    		while(lvlSize-- > 0) {
    			TreeNode t = queue.peek();
    			queue.poll();
    			if(t==null) {
    				ans += "#" + ",";
    				continue;
    			}
    			ans += String.valueOf(t.val) + ",";
    			if(t.left != null) {
    				queue.offer(t.left);
    			}else {
    				queue.offer(null);
    			}
    			if(t.right != null) {
    				queue.offer(t.right);
    			}else {
    				queue.offer(null);
    			}
    		}
    	}
    	int end = ans.length();
    	while(end> 0 && ans.charAt(end-1)=='#') {
    		end--;
    	}
    
    	 ans = ans.substring(0,end);
               return ans;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data == "" )
        return null;
        Queue<TreeNode> q = new LinkedList<>();
        String tokens[] = data.split(",");
        TreeNode root = new TreeNode(Integer.parseInt(tokens[0]));
        q.offer(root);
        int i = 1;

        while(!q.isEmpty() && i < tokens.length){
            TreeNode curr = q.poll();

            if(!tokens[i].equals("#")){
                curr.left = new TreeNode(Integer.parseInt(tokens[i]));
                q.offer(curr.left);
            }
            i++;

             if(!tokens[i].equals("#")){
                curr.right = new TreeNode(Integer.parseInt(tokens[i]));
                q.offer(curr.right);
            }
            i++;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));