import java.util.*;
class UnionUnSortedDuplicate9
{
    public static ArrayList<Integer> union(int a[], int m,int b[],int n)
    {
        ArrayList<Integer> res = new ArrayList<>();
        Arrays.sort(a);
        Arrays.sort(b);
        int i = 0, j = 0;
        while (i < m && j < n) {
            while (i > 0 && i < m && a[i - 1] == a[i]) {
                i++;
            }
            while (j > 0 && j < n && b[j - 1] == b[j]) {
                j++;
            }
            if (i >= m || j >= n)
                break;
            if (a[i] < b[j]) {
                res.add(a[i]);
                i++;
            }
            else if (a[i] > b[j]) {
                res.add(b[j]);
                j++;
            }
            else {
                res.add(a[i]);
                i++;
                j++;
            }
        }
        while (i < m) {
            if (i == 0 || a[i - 1] != a[i]) {
                res.add(a[i]);
            }

            i++;
        }
        while (j < n) {
            if (j == 0 || b[j - 1] != b[j]) {
                res.add(b[j]);
            }
            j++;
        }
        return res;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
    
        System.out.print("Enter 1st array size: ");
        int n = sc.nextInt();
        System.out.print("Enter 2nd array size: ");
        int m = sc.nextInt();
        int a[] = new int[n];
        int b[] = new int[m];
        System.out.println("Enter 1st array elements in sorted order: ");
        for(int i=0;i<n;i++)
           a[i]=sc.nextInt();
        System.out.println("Enter 2nd array elements in sorted order: ");
        for(int i=0;i<m;i++)
           b[i]=sc.nextInt();
        System.out.println("Union of two arrays is : "+union(a,n,b,m));
        
    }
}