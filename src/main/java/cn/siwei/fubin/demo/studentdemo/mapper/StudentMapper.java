package cn.siwei.fubin.demo.studentdemo.mapper;

import cn.siwei.fubin.swmybatisenhance.mapper.BaseMapperPlus;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface Student extends BaseMapperPlus<Student> {
}
