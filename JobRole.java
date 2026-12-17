package careerguidance;

public class JobRole {
    private int roleId;
    private String roleName;
    private String description;

    public JobRole(int roleId, String roleName, String description) {
        this.roleId = roleId;
        this.roleName = roleName;
        this.description = description;
    }

    public int getRoleId() {
        return roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return roleName;
    }
}