/*
 * This class represents a Department entity.
 * Its attributes correspond to the columns of the "departments" table.
 */

package com.github.marquipor.departmentmanagerjdbc;

import java.util.Objects;

public class Department {
    private int code;
    private String name;
    private int locationId;
    private int managerId;
    
    public Department(){
        
    }
    
    public Department(int code, String name, int locationId, int managerId){
        this.code=code;
        this.name=name;
        this.locationId=locationId;
        this.managerId=managerId;
        
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLocationId() {
        return locationId;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }

    public int getManagerId() {
        return managerId;
    }

    public void setManagerId(int managerId) {
        this.managerId = managerId;
    }
       
    @Override
    public String toString(){
        return "Department{" +
                "code=" + code +
                ", name='" + name + '\'' +
                ", locationId=" + locationId +
                ", managerId=" + managerId +
                '}';
    }
    
    @Override
    public boolean equals(Object o){
        if (this==o) return true;
        if(o==null || getClass() != o.getClass()) return false;
        Department that = (Department)o;
        
        return code ==that.code;
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(code);
    }
}
   
    
