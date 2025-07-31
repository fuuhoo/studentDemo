package cn.siwei.fubin.demo.studentdemo.service;

import cn.siwei.fubin.demo.studentdemo.model.SchoolClass;

import java.util.List;

public interface ClassService {
    Long addClass(SchoolClass c);
    List<SchoolClass> getClassList(SchoolClass schoolClass);
}
