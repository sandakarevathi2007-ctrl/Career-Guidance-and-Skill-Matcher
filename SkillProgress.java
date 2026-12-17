
package careerguidance;

public class SkillProgress {

    private int progressId;
    private int studentId;
    private int skillId;
    private String status;

    public SkillProgress(int progressId, int studentId,
                         int skillId, String status) {
        this.progressId = progressId;
        this.studentId = studentId;
        this.skillId = skillId;
        this.status = status;
    }

    public int getProgressId() {
        return progressId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getSkillId() {
        return skillId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
