import java.util.*;

/* ================= PERSON → USER ================= */
class Person
{
    int id;
    String name;
    Person(int id, String name)
    {
        this.id = id;
        this.name = name;
    }
    void displayPerson()
    {
        System.out.println("ID: " + id + "| Name: " + name);
    }
}

class User extends Person
{
    {
        System.out.println("User object created");
    }

    String email;
    double balance;
    User(int id, String name,String email)
    {
        super(id, name);
        this.email= email;
        balance = 0;
    }
    void displayUser()
    {
        displayPerson();
        System.out.println("Email: " + email + "| Balance: " + balance);
    }
}
/* ================= GROUP ================= */
class Group
{
    {
        System.out.println("Group object created");
    }

    int groupId;
    String groupName;
    User[] members = new User[20];// array of users
    int memberCount = 0;

    Group(int groupId, String groupName)
    {
        this.groupId = groupId;
        this.groupName = groupName;
    }
    void addMember(User u)
    {
        for (int i = 0; i<memberCount; i++)
        {
            if (members[i].id == u.id)
            {
                System.out.println("User already in group");
                return;
            }
        }
        members[memberCount++] = u;
    }

}
/* ================= EXPENSE ================= */
class Expense {
    int id;
    String description;
    double amount;
    User paidBy;
    String groupName;
    String date;
    String splitType;   // EQUAL / EXACT / PERCENTAGE

    Expense(int id, String desc, double amt, User paidBy,
            String groupName, String date, String splitType)
    {
        this.id = id;
        this.description = desc;
        this.amount = amt;
        this.paidBy = paidBy;
        this.groupName = groupName;
        this.date = date;
        this.splitType = splitType;
    }

    void display()
    {
        System.out.println(
                "Expense ID: " + id +
                        " | Desc: " + description +
                        " | Amount: " + amount +
                        " | Paid By: " + paidBy.name +
                        " | Group: " + groupName +
                        " | Date: " + date +
                        " | Split Type: " + splitType
        );
    }
}


/* ================= MAIN CLASS ================= */
public class SharedExpenseTracker
{
    static Scanner sc= new Scanner(System.in);
    static boolean running = true;

    // User data
    static User[] users = new User[50];
    static int userCount= 0;

    // Group data
    static Group[] groups = new Group[20];
    static int groupCount= 0;

    // Expense data
    static Expense[] expenses= new Expense[50];
    static int expenseCount= 0;
    static int expenseIdCounter= 1;

    // Monthly Budget
    static String[] budgetMonth= new String[12];
    static double[] budgetAmount= new double[12];
    static int budgetCount= 0;

    static Random rand = new Random();

    static int[] usedUserIds = new int[100];
    static int usedUserIdCount = 0;

    static int[] usedGroupIds = new int[50];
    static int usedGroupIdCount = 0;
    static {
        System.out.println("SharedExpenseTracker class loaded");
    }


    static void showMainMenu()
    {
        System.out.println("\n===== SHARED EXPENSE TRACKER =====");
        System.out.println("1. User Management");
        System.out.println("2. Group Management");
        System.out.println("3. Expense Management");
        System.out.println("4. Reports & Summary");
        System.out.println("5. Exit");
    }

    static void showUserMenu()
    {
        System.out.println("\n--- USER MENU ---");
        System.out.println("1. Add User");
        System.out.println("2. View Users");
        System.out.println("3. Search User by Name");
        System.out.println("4. Update User Details");
        System.out.println("5. Delete User");
        System.out.println("6. View User Profile");
        System.out.println("7. Back");
    }

    static void showGroupMenu()
    {
        System.out.println("\n--- GROUP MENU ---");
        System.out.println("1. Create Group and Add User");
        System.out.println("2. View Groups");
        System.out.println("3. Remove User from Group");
        System.out.println("4. Rename Group");
        System.out.println("5. Delete Group");
        System.out.println("6. View Group Expense Summary");
        System.out.println("7. Back");
    }

    static void showExpenseMenu()
    {
        System.out.println("\n--- EXPENSE MENU ---");
        System.out.println("1. Add Expense");
        System.out.println("2. Edit Expense");
        System.out.println("3. Delete Expense");
        System.out.println("4. View Expenses by User");
        System.out.println("5. View Expenses by Group");
        System.out.println("6. View Expenses by Date");
        System.out.println("7. Back");
    }

    static void showReportMenu()
    {
        System.out.println("\n--- REPORT & SUMMARY ---");
        System.out.println("1. Show Balances");
        System.out.println("2. Settle Balance");
        System.out.println("3. Clear User Balance");
        System.out.println("4. Monthly Expense Report");
        System.out.println("5. Weekly Expense Report");
        System.out.println("6. Set Monthly Budget");
        System.out.println("7. Smart Settlement Optimizer");
        System.out.println("8. Check Overspending Alerts");
        System.out.println("9. Back");
    }

    static int generateUniqueUserId()
    {
        int id;
        boolean exists;

        do {
            id = 1000 + rand.nextInt(9000);
            exists = false;

            for (int i = 0; i < usedUserIdCount; i++)
            {
                if (usedUserIds[i] == id)
                {
                    exists = true;
                    break;
                }
            }
        } while (exists);

        usedUserIds[usedUserIdCount++] = id;
        return id;
    }
    static int generateUniqueGroupId()
    {
        int id;
        boolean exists;

        do {
            id = 100 + rand.nextInt(900);
            exists = false;

            for (int i = 0; i < usedGroupIdCount; i++)
            {
                if (usedGroupIds[i] == id)
                {
                    exists = true;
                    break;
                }
            }
        } while (exists);

        usedGroupIds[usedGroupIdCount++] = id;
        return id;
    }








    public static void main(String[] args)
    {
        while (running)
        {
            showMainMenu();
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice)
            {
                case 1 -> userMenuHandler();
                case 2 -> groupMenuHandler();
                case 3 -> expenseMenuHandler();
                case 4 -> reportMenuHandler();
                case 5 -> {
                    System.out.println("Exiting...");
                    running = false;
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
    static void userMenuHandler()
    {
        while (true)
        {
            showUserMenu();
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch)
            {
                case 1 -> addUser();
                case 2 -> viewUsers();
                case 3 -> searchUserByName();
                case 4 -> updateUserDetails();
                case 5 -> deleteUser();
                case 6 -> viewUserProfile();
                case 7 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void groupMenuHandler()
    {
        while (true)
        {
            showGroupMenu();
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch)
            {
                case 1 -> createGroupAndAddUser();
                case 2 -> viewGroups();
                case 3 -> removeUserFromGroup();
                case 4 -> renameGroup();
                case 5 -> deleteGroup();
                case 6 -> viewGroupExpenseSummary();
                case 7 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void expenseMenuHandler()
    {
        while (true)
        {
            showExpenseMenu();
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch)
            {
                case 1 -> addExpense();
                case 2 -> editExpense();
                case 3 -> deleteExpense();
                case 4 -> expensesByUser();
                case 5 -> expensesByGroup();
                case 6 -> expensesByDate();
                case 7 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void reportMenuHandler()
    {
        while (true)
        {
            showReportMenu();
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch)
            {
                case 1 -> showBalances();
                case 2 -> settleBalance();
                case 3 -> clearBalance();
                case 4 -> monthlyReport();
                case 5 -> weeklyReport();
                case 6 -> setMonthlyBudget();
                case 7 -> smartSettlementOptimizer();
                case 8 -> {
                    System.out.print("Enter month and year (MM-yyyy): ");
                    String m = sc.nextLine();
                    checkOverspending(m);
                }

                case 9 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }





    // Case-1
    static void addUser()
    {
        if (userCount>= users.length) {
            System.out.println("User limit reached! Cannot add more users.");
            return;
        }

        System.out.print("Enter name: ");
        String name = sc.nextLine();
        int id = generateUniqueUserId();
        System.out.println("Generated User ID: " + id);
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        for (int i = 0; i<userCount; i++)
        {
            if (users[i].id == id)
            {
                System.out.println("User ID already exists!");
                return;
            }
        }

        users[userCount++]= new User(id, name, email);
        System.out.println("User added successfully!");
    }
    // Case-2
    static void viewUsers()
    {
        if (userCount== 0)
        {
            System.out.println("No users available");
            return;
        }
        for (int i = 0; i<userCount; i++)
        {
            users[i].displayUser();
        }
    }
    // Case-3
    static void searchUserByName()
    {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        for (int i=0;i<userCount;i++)
        {
            if (users[i].name.equalsIgnoreCase(name))
            {
                users[i].displayUser();
                return;
            }
        }
        System.out.println("User not found");
    }
    // Case-4
    static void updateUserDetails()
    {
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i<userCount; i++)
        {
            if (users[i].id == id)
            {
                System.out.print("Enter new name: ");
                users[i].name = sc.nextLine();

                System.out.print("Enter new email: ");
                users[i].email = sc.nextLine();

                System.out.println("User updated");
                return;
            }
        }
        System.out.println("User not found");
    }
    // Case-5
    static void deleteUser()
    {
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i<userCount; i++)
        {
            if (users[i].id == id)
            {
                // remove user's expenses
                for (int e = 0; e <expenseCount; e++)
                {
                    if (expenses[e].paidBy.id == id)
                    {
                        expenses[e] = expenses[expenseCount- 1];
                        expenseCount--;
                        e--;
                    }
                }
                // remove user from groups
                for (int g = 0; g <groupCount; g++)
                {
                    Group gr = groups[g];
                    for (int j = 0; j <gr.memberCount; j++)
                    {
                        if (gr.members[j].id == id)
                        {
                            gr.members[j] = gr.members[gr.memberCount - 1];
                            gr.memberCount--;
                            break;
                        }
                    }
                }

                users[i].balance=0;
                users[i] = users[userCount- 1];
                userCount--;
                System.out.println("User deleted successfully");
                return;
            }
        }
        System.out.println("User not found");
    }
    // Case-6
    static void viewUserProfile()
    {
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (int i=0;i<userCount;i++)
        {
            if (users[i].id==id)
            {
                users[i].displayUser();
                return;
            }
        }
        System.out.println("User not found");
    }
    // Case-7
    static void createGroupAndAddUser()
    {
        System.out.print("Enter group name: ");
        String groupName = sc.nextLine();

        int groupId = generateUniqueGroupId();
        System.out.println("Generated Group ID: " + groupId);


        for (int i = 0; i<groupCount; i++)
        {
            if (groups[i].groupId == groupId)
            {
                System.out.println("Group ID already exists!");
                return;
            }
        }
        if (groupCount>=10)
        {
            System.out.println("Group limit reached! Cannot create more groups.");
            return;
        }

        Group g = new Group(groupId,groupName);
        System.out.println("\nAvailable Users:");
        for (int i = 0; i < userCount; i++)
        {
            System.out.println("ID: " + users[i].id + " | Name: " + users[i].name);
        }
        groups[groupCount++] = g;

        System.out.print("How many user do you want in this group?");
        int n= sc.nextInt();

        for (int i = 0; i< n; i++)
        {
            if (g.memberCount>= g.members.length)
            {
                System.out.println("Group member limit reached! Cannot add more users.");
                break;
            }

            System.out.print("Enter user id: ");
            int uid= sc.nextInt();
            boolean found=false;

            for (int j = 0; j <userCount; j++)
            {
                if(users[j].id==uid)
                {
                    g.addMember(users[j]);
                    found=true;
                    break;
                }
            }
            if (!found)
            {
                System.out.println("User not found,skipping...");
            }
        }
        sc.nextLine();
        System.out.println("Group created");
    }
    // Case-8
    static void viewGroups()
    {
        if (userCount== 0)
        {
            System.out.println("No users available");
            return;
        }
        for (int i = 0; i<groupCount; i++)
        {
            System.out.println("Group Id: " + groups[i].groupId);
            System.out.println("Group Name: " + groups[i].groupName);
            System.out.println("Members:");
            for (int j = 0; j <groups[i].memberCount; j++)
                System.out.println("- " + groups[i].members[j].name);
        }
    }
    // Case-9
    static void removeUserFromGroup()
    {
        System.out.print("Enter group id: ");
        int gid = sc.nextInt();

        System.out.print("Enter user id: ");
        int uid = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i<groupCount; i++)
        {
            if (groups[i].groupId == gid)
            {
                Group g = groups[i];

                for (int j = 0; j <g.memberCount; j++)
                {
                    if (g.members[j].id == uid)
                    {
                        g.members[j] = g.members[g.memberCount - 1];
                        g.memberCount--;
                        System.out.println("User removed from group");
                        return;
                    }
                }
                System.out.println("User not found in this group");
                return;
            }
        }
        System.out.println("Group not found");
    }
    // Case-10
    static void renameGroup()
    {
        System.out.print("Enter group name: ");
        String oldName = sc.nextLine();
        for (int i = 0; i<groupCount; i++)
        {
            if (groups[i].groupName.equalsIgnoreCase(oldName))
            {
                System.out.print("Enter new group name: ");
                groups[i].groupName = sc.nextLine();
                System.out.println("Group renamed.");
                return;
            }
        }
        System.out.println("Group not found.");
    }
    // Case-11
    static void deleteGroup()
    {
        System.out.print("Enter group name: ");
        String gname = sc.nextLine();

        int groupIndex = -1;
        for (int i = 0; i<groupCount; i++) {
            if (groups[i].groupName.equalsIgnoreCase(gname)) {
                groupIndex = i;
                break;
            }
        }

        if (groupIndex == -1) {
            System.out.println("Group not found.");
            return;
        }

        // Adjust balances for all expenses of this group
        for (int e = 0; e <expenseCount; e++) {
            if (expenses[e].groupName.equalsIgnoreCase(gname))
            {
                if (groups[groupIndex].memberCount == 0)
                    continue;
                double share = expenses[e].amount / groups[groupIndex].memberCount;
                for (int m = 0; m <groups[groupIndex].memberCount; m++)
                    groups[groupIndex].members[m].balance += share;
                expenses[e].paidBy.balance -= expenses[e].amount;
            }
        }

        // Delete group expenses
        for (int e = 0; e <expenseCount; e++) {
            if (expenses[e].groupName.equalsIgnoreCase(gname)) {
                expenses[e] = expenses[expenseCount- 1];
                expenseCount--;
                e--;
            }
        }

        // Delete group
        groups[groupIndex] = groups[groupCount- 1];
        groupCount--;
        System.out.println("Group deleted.");
    }
    // Case-12
    static void viewGroupExpenseSummary()
    {
        System.out.print("Enter group name: ");
        String gname = sc.nextLine();
        double total = 0;

        for (int i = 0; i<expenseCount; i++)
        {
            if (expenses[i].groupName.equalsIgnoreCase(gname))
            {
                total += expenses[i].amount;
            }
        }

        System.out.println("Total expense for group " + gname + " = " + total);
    }
    // Case-13
    static void addExpense()
    {
        if (expenseCount >= expenses.length)
        {
            System.out.println("Expense limit reached");
            return;
        }

        System.out.print("Enter group name: ");
        String gname = sc.nextLine();

        Group selectedGroup = null;
        for (int i = 0; i < groupCount; i++)
        {
            if (groups[i].groupName.equalsIgnoreCase(gname))
            {
                selectedGroup = groups[i];
                break;
            }
        }

        if (selectedGroup == null)
        {
            System.out.println("Group not found");
            return;
        }

        System.out.print("Enter user name who paid: ");
        String uname = sc.nextLine();

        User payer = null;
        for (int i = 0; i < selectedGroup.memberCount; i++)
        {
            if (selectedGroup.members[i].name.equalsIgnoreCase(uname))
            {
                payer = selectedGroup.members[i];
                break;
            }
        }

        if (payer == null)
        {
            System.out.println("User not found in group");
            return;
        }

        System.out.print("Enter description: ");
        String desc = sc.nextLine();

        System.out.print("Enter total amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        /* ---------- SPLIT TYPE ---------- */
        System.out.println("Choose Split Type:");
        System.out.println("1. Equal Split");
        System.out.println("2. Exact Amount Split");
        System.out.println("3. Percentage Split");

        int choice = sc.nextInt();
        sc.nextLine();

        /* ---------- APPLY SPLIT ---------- */

        if (choice == 1)   // EQUAL SPLIT
        {
            double share = amt / selectedGroup.memberCount;

            for (int i = 0; i < selectedGroup.memberCount; i++)
                selectedGroup.members[i].balance -= share;

            payer.balance += amt;
        }

        else if (choice == 2)  // EXACT SPLIT
        {
            double total = 0;

            for (int i = 0; i < selectedGroup.memberCount; i++)
            {
                System.out.print("Enter amount for " +
                        selectedGroup.members[i].name + ": ");
                double share = sc.nextDouble();

                selectedGroup.members[i].balance -= share;
                total += share;
            }
            sc.nextLine();

            if (total != amt)
            {
                System.out.println("Error! Split total must equal expense amount.");
                return;
            }

            payer.balance += amt;
        }

        else if (choice == 3)  // PERCENTAGE SPLIT
        {
            double percentTotal = 0;

            for (int i = 0; i < selectedGroup.memberCount; i++)
            {
                System.out.print("Enter percentage for " +
                        selectedGroup.members[i].name + ": ");
                double percent = sc.nextDouble();

                double share = (amt * percent) / 100;
                selectedGroup.members[i].balance -= share;
                percentTotal += percent;
            }
            sc.nextLine();

            if (percentTotal != 100)
            {
                System.out.println("Error! Total percentage must be 100%");
                return;
            }

            payer.balance += amt;
        }

        else
        {
            System.out.println("Invalid split type");
            return;
        }

        expenses[expenseCount++] =
                new Expense(expenseIdCounter++, desc, amt, payer, gname, date, "CUSTOM");

        System.out.println("Expense added successfully");
    }
    // Case-14
    static void editExpense()
    {
        System.out.print("Enter expense id: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i<expenseCount; i++)
        {
            if (expenses[i].id == id)
            {
                Expense exp = expenses[i];

                // find group
                Group g = null;
                for (int k = 0; k <groupCount; k++)
                {
                    if (groups[k].groupName.equalsIgnoreCase(exp.groupName))
                    {
                        g = groups[k];
                        break;
                    }
                }

                if (g == null) return;

                double oldAmt = exp.amount;
                double oldShare = oldAmt / g.memberCount;

                // reverse old split
                for (int m = 0; m <g.memberCount; m++)
                {
                    g.members[m].balance += oldShare;
                }
                exp.paidBy.balance -= oldAmt;

                // new amount
                System.out.print("Enter new amount: ");
                double newAmt = sc.nextDouble();
                sc.nextLine();

                exp.amount = newAmt;
                double newShare = newAmt / g.memberCount;

                // apply new split
                for (int m = 0; m <g.memberCount; m++)
                    g.members[m].balance -= newShare;

                exp.paidBy.balance += newAmt;

                System.out.println("Expense updated successfully");
                return;
            }
        }
        System.out.println("Expense not found");
    }
    // Case-15
    static void deleteExpense()
    {
        System.out.print("Enter expense id: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i<expenseCount; i++)
        {
            if (expenses[i].id == id)
            {
                Expense exp = expenses[i];

                Group g = null;
                for (int k = 0; k <groupCount; k++)
                {
                    if (groups[k].groupName.equalsIgnoreCase(exp.groupName))
                    {
                        g = groups[k];
                        break;
                    }
                }

                if (g != null)
                {
                    double share = exp.amount / g.memberCount;

                    // restore balances
                    for (int m = 0; m <g.memberCount; m++)
                        g.members[m].balance += share;

                    exp.paidBy.balance -= exp.amount;
                }

                expenses[i] = expenses[expenseCount- 1];
                expenseCount--;

                System.out.println("Expense deleted successfully");
                return;
            }
        }
        System.out.println("Expense not found");
    }
    // Case-16
    static void expensesByUser()
    {
        System.out.print("Enter user name: ");
        String uname = sc.nextLine();
        boolean found = false;

        for (int i = 0; i<expenseCount; i++)
        {
            if (expenses[i].paidBy.name.equalsIgnoreCase(uname))
            {
                expenses[i].display();
                found = true;
            }
        }
        if (!found)
            System.out.println("No expenses found for this user.");
    }
    // Case-17
    static void expensesByGroup()
    {
        System.out.print("Enter group name: ");
        String gname = sc.nextLine();
        boolean found = false;

        for (int i = 0; i<expenseCount; i++)
        {
            if (expenses[i].groupName.equalsIgnoreCase(gname))
            {
                expenses[i].display();
                found = true;
            }
        }

        if (!found)
            System.out.println("No expenses found for this group");
    }
    // Case-18
    static void expensesByDate()
    {
        System.out.print("Enter date (dd-mm-yyyy): ");
        String searchDate = sc.nextLine();
        boolean found = false;

        for (int i = 0; i<expenseCount; i++)
        {
            if (expenses[i].date.equals(searchDate))
            {
                expenses[i].display();
                found = true;
            }
        }

        if (!found)
        {
            System.out.println("No expenses found on this date.");
        }
    }
    // Case-19
    static void showBalances()
    {
        for (int i = 0; i<userCount; i++)
        {
            System.out.println(users[i].name + " Balance: " + users[i].balance);
        }
    }
    // Case-20
    static void settleBalance()
    {
        System.out.print("Enter payer name: ");
        String payer = sc.nextLine();

        System.out.print("Enter receiver name: ");
        String receiver = sc.nextLine();

        if (payer.equalsIgnoreCase(receiver))
        {
            System.out.println("Payer and receiver cannot be same.");
        }
        else {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble();
            sc.nextLine();

            int pIndex = -1, rIndex = -1;

            for (int i = 0; i<userCount; i++) {
                if (users[i].name.equalsIgnoreCase(payer)) pIndex = i;
                if (users[i].name.equalsIgnoreCase(receiver)) rIndex = i;
            }

            if (pIndex == -1 || rIndex == -1) {
                System.out.println("User not found");
                return;
            }
            // Optional validation depending on system rules
            if (users[pIndex].balance < amt) {
                System.out.println("Insufficient balance");
                return;
            }

            users[pIndex].balance -= amt;
            users[rIndex].balance += amt;

            System.out.println("Balance settled successfully");
        }
    }
    // Case-21
    static void clearBalance()
    {
        System.out.print("Enter name: ");
        String uname = sc.nextLine();
        for (int i = 0; i<userCount; i++)
        {
            if (users[i].name.equalsIgnoreCase(uname))
            {
                users[i].balance = 0;
                System.out.println("Balance cleared.");
                return;
            }
        }
        System.out.println("User not found");
    }
    // Case-22
    static void monthlyReport()
    {
        System.out.print("Enter month and year (MM-yyyy): ");
        String monthYear = sc.nextLine(); // e.g., "01-2026"

        double total = 0;
        boolean found = false;

        for (int i = 0; i<expenseCount; i++)
        {
            if (expenses[i].date.substring(3).equals(monthYear))
            {
                total += expenses[i].amount;
                found = true;
            }
        }

        if (found)
            System.out.println("Total expenses for " + monthYear + " = " + total);
        else
            System.out.println("No expenses found for " + monthYear);
    }
    // Case-23
    static void weeklyReport()
    {
        System.out.print("Enter month and year (MM-yyyy): ");
        String monthYear = sc.nextLine();

        System.out.print("Enter week number (1-5): ");
        int week = sc.nextInt();
        sc.nextLine();
        if (week < 1 || week > 5)
        {
            System.out.println("Invalid week number");
            return;
        }

        int startDay = (week - 1) * 7 + 1;
        int endDay = startDay + 6;
        double total = 0;
        boolean found = false;

        for (int i = 0; i<expenseCount; i++)
        {
            String date = expenses[i].date;
            //int day = (date.charAt(0) - '0') * 10 + (date.charAt(1) - '0');
            int day = Integer.parseInt(date.substring(0, 2));

            if (date.substring(3).equals(monthYear) && day >= startDay&& day <= endDay&& day <= 31)
            {
                total += expenses[i].amount;
                found = true;
            }
        }

        if (found)
            System.out.println("Weekly expense total = " + total);
        else
            System.out.println("No expenses found for this week");
    }
    // Case-24
    static void setMonthlyBudget()
    {
        System.out.print("Enter month and year (MM-yyyy): ");
        String monthYear = sc.nextLine();

        System.out.print("Enter monthly budget: ");
        double budget = sc.nextDouble();
        sc.nextLine();

        for (int i = 0; i<budgetCount; i++)
        {
            if (budgetMonth[i].equals(monthYear))
            {
                budgetAmount[i] = budget;
                System.out.println("Budget updated for " + monthYear);
                return;
            }
        }
        if (budgetCount>=12)
        {
            System.out.println("Budget limit reached");
            return;
        }
        budgetMonth[budgetCount] = monthYear;
        budgetAmount[budgetCount] = budget;
        budgetCount++;

        double total = 0;

        for (int i = 0; i<expenseCount; i++)
        {
            if (expenses[i].date.substring(3).equals(monthYear))
            {
                total += expenses[i].amount;
            }
        }

        System.out.println("Total expense for " + monthYear + " = " + total);

        if (total > budget)
            System.out.println("Warning: Budget exceeded!");
        else
            System.out.println("You are within the budget.");
    }

    // Case-25 : SMART SETTLEMENT OPTIMIZER
    static void smartSettlementOptimizer()
    {
        System.out.println("\n--- SMART SETTLEMENT OPTIMIZER ---");

        User[] debtors = new User[userCount];
        User[] creditors = new User[userCount];

        int dCount = 0, cCount = 0;

        // Separate debtors and creditors
        for (int i = 0; i < userCount; i++)
        {
            if (users[i].balance < 0)
                debtors[dCount++] = users[i];
            else if (users[i].balance > 0)
                creditors[cCount++] = users[i];
        }

        if (dCount == 0 && cCount == 0)
        {
            System.out.println("All balances are already settled.");
            return;
        }

        int i = 0, j = 0;

        while (i < dCount && j < cCount)
        {
            double pay = Math.min(
                    -debtors[i].balance,
                    creditors[j].balance
            );

            System.out.println(
                    debtors[i].name + " pays " +
                            creditors[j].name + " : " + pay
            );

            debtors[i].balance += pay;
            creditors[j].balance -= pay;

            if (debtors[i].balance == 0) i++;
            if (creditors[j].balance == 0) j++;
        }

        System.out.println("Smart settlement completed successfully.");
    }

    // case-26
    // ===== OVESPENDING ALERT SYSTEM =====
    static void checkOverspending(String monthYear)
    {
        double budget = -1;

        // Find budget for the month
        for (int i = 0; i < budgetCount; i++)
        {
            if (budgetMonth[i].equals(monthYear))
            {
                budget = budgetAmount[i];
                break;
            }
        }

        if (budget == -1)
            return; // no budget set, no alert

        double totalExpense = 0;

        for (int i = 0; i < expenseCount; i++)
        {
            if (expenses[i].date.substring(3).equals(monthYear))
            {
                totalExpense += expenses[i].amount;
            }
        }

        if (totalExpense >= budget)
        {
            System.out.println(" ALERT: Budget exceeded for " + monthYear);
        }
        else if (totalExpense >= budget * 0.8)
        {
            System.out.println(" WARNING: You have used 80% of your budget for " + monthYear);
        }
    }


}
