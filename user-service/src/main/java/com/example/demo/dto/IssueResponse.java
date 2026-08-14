package com.example.demo.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class IssueResponse 
{
	
	private Integer id;
    private String summary;
    private String description;
    private String priority;      // String here — Issue Service sends the enum as text (e.g. "HIGH")
    private String status;        // String
    private String type;          // String
    private Integer project;
    private Integer assignee;
    private Integer createdBy;
    private String sprint;
    private Integer storyPoint;
    private String tags;
    private LocalDate createdOn;
    private LocalDate lastUpdated;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Integer getProject() {
		return project;
	}
	public void setProject(Integer project) {
		this.project = project;
	}
	public Integer getAssignee() {
		return assignee;
	}
	public void setAssignee(Integer assignee) {
		this.assignee = assignee;
	}
	public Integer getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}
	public String getSprint() {
		return sprint;
	}
	public void setSprint(String sprint) {
		this.sprint = sprint;
	}
	public Integer getStoryPoint() {
		return storyPoint;
	}
	public void setStoryPoint(Integer storyPoint) {
		this.storyPoint = storyPoint;
	}
	public String getTags() {
		return tags;
	}
	public void setTags(String tags) {
		this.tags = tags;
	}
	public LocalDate getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(LocalDate createdOn) {
		this.createdOn = createdOn;
	}
	public LocalDate getLastUpdated() {
		return lastUpdated;
	}
	public void setLastUpdated(LocalDate lastUpdated) {
		this.lastUpdated = lastUpdated;
	}
	@Override
	public String toString() {
		return "IssueResponse [id=" + id + ", summary=" + summary + ", description=" + description + ", priority="
				+ priority + ", status=" + status + ", type=" + type + ", project=" + project + ", assignee="
				+ assignee + ", createdBy=" + createdBy + ", sprint=" + sprint + ", storyPoint=" + storyPoint
				+ ", tags=" + tags + ", createdOn=" + createdOn + ", lastUpdated=" + lastUpdated + "]";
	}
	public IssueResponse(Integer id, String summary, String description, String priority, String status,
			String type, Integer project, Integer assignee, Integer createdBy, String sprint, Integer storyPoint,
			String tags, LocalDate createdOn, LocalDate lastUpdated) {
		super();
		this.id = id;
		this.summary = summary;
		this.description = description;
		this.priority = priority;
		this.status = status;
		this.type = type;
		this.project = project;
		this.assignee = assignee;
		this.createdBy = createdBy;
		this.sprint = sprint;
		this.storyPoint = storyPoint;
		this.tags = tags;
		this.createdOn = createdOn;
		this.lastUpdated = lastUpdated;
	}
	public IssueResponse() {
		super();
		// TODO Auto-generated constructor stub
	}


}
