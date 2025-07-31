package cn.siwei.fubin.demo.studentdemo.service.Impl;

import cn.siwei.fubin.demo.studentdemo.mapper.SchoolClassMapper;
import cn.siwei.fubin.demo.studentdemo.model.SchoolClass;
import cn.siwei.fubin.demo.studentdemo.service.ClassService;
import cn.siwei.fubin.swmybatisenhance.helper.FilterWrapperHelper;
import cn.siwei.fubin.swmybatisenhance.helper.ForeignKeyVoExtendUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;


@Service
public class ClassServiceImpl implements ClassService {

    @Autowired
    SchoolClassMapper schoolClassMapper;

    @Autowired
    FilterWrapperHelper<SchoolClass> filterWrapperHelper;


    @Override
    public Long addClass(SchoolClass c) {
        int insert = schoolClassMapper.insert(c);
        return c.getId();
    }

    @Override
    public List<SchoolClass> getClassList(SchoolClass schoolClass) {
        LambdaQueryWrapper<SchoolClass> lambdaWrapperbyFiledAnnotion = filterWrapperHelper.getLambdaWrapperbyFiledAnnotion(schoolClass);
        List<SchoolClass> schoolClasses = schoolClassMapper.selectList(lambdaWrapperbyFiledAnnotion);
        List<SchoolClass> extendNameList = ForeignKeyVoExtendUtil.getExtendNameList(schoolClasses, SchoolClass.class);
        return extendNameList;
    }
}
