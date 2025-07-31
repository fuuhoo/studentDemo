package cn.siwei.fubin.demo.studentdemo.model;


import cn.siwei.fubin.demo.studentdemo.mapper.StudentMapper;
import cn.siwei.fubin.swmybatisenhance.annotation.VoExtendList;
import cn.siwei.fubin.swmybatisenhance.constant.VoExtendType;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.List;

@Data
@TableName(value = "class")
public class Class {
    @TableId(type = IdType.ASSIGN_UUID)
    Long id;


    String name;

    /**
    * @description: 班级内的所有学生的信息
    */
    @TableField(exist = false)
    @VoExtendList(extMapper = StudentMapper.class,selfIdInExtModel = "classId",type = VoExtendType.OBJECT)
    List<Student> studentList;

    /**
     * @description: 班级内的所有学生的姓名
     */
    @TableField(exist = false)
    @VoExtendList(extMapper = StudentMapper.class,selfIdInExtModel = "classId",type = VoExtendType.OBJECT)
    List<String> studentNameList;
}
