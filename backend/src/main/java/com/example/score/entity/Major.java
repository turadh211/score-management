package com.example.score.entity;

import java.time.LocalDateTime;

public class Major {
    private Long majorId;
    private String majorName;
    private String college;
    private LocalDateTime createTime;

    public Long getMajorId() { return majorId; }
    public void setMajorId(Long majorId) { this.majorId = majorId; }
    public String getMajorName() { return majorName; }
    public void setMajorName(String majorName) { this.majorName = majorName; }
    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}