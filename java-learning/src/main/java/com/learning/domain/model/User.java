package com.learning.domain.model;

/**
 * 用户实体：按 id 判定同一用户（姓名不参与去重）。
 */
public class User {

    private int id;
    private String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    /** 业务规则：id 相同即视为同一个用户，姓名不参与比较。 */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof User)) {
            return false;
        }
        User other = (User) obj;
        return this.id == other.id;
    }

    /** 必须与 equals 保持一致：equals 相等的对象 hashCode 必须相等。 */
    @Override
    public int hashCode() {
        return id;
    }
}
