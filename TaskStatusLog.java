package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class TaskStatusLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long statusLogId;

    private String oldStatus;
    private String newStatus;

    @ManyToOne
    private Task task;

    @ManyToOne
    private User changedByUser;

    public TaskStatusLog() {
    }

    public TaskStatusLog(long statusLogId, String oldStatus, String newStatus,
                         Task task, User changedByUser) {
        this.statusLogId = statusLogId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.task = task;
        this.changedByUser = changedByUser;
    }

    public long getId() {
        return statusLogId;
    }

    public void setId(long id) {
        this.statusLogId = id;
    }

    public long getStatusLogId() {
        return statusLogId;
    }

    public void setStatusLogId(long statusLogId) {
        this.statusLogId = statusLogId;
    }

    public String getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(String oldStatus) {
        this.oldStatus = oldStatus;
    }

    public String getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(String newStatus) {
        this.newStatus = newStatus;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public User getChangedByUser() {
        return changedByUser;
    }

    public void setChangedByUser(User changedByUser) {
        this.changedByUser = changedByUser;
    }
}
