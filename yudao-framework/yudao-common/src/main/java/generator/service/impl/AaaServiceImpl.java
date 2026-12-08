package generator.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import generator.domain.Aaa;
import generator.service.AaaService;
import generator.mapper.AaaMapper;
import org.springframework.stereotype.Service;

/**
* @author zhang
* @description 针对表【aaa】的数据库操作Service实现
* @createDate 2025-04-21 15:09:55
*/
@Service
public class AaaServiceImpl extends ServiceImpl<AaaMapper, Aaa>
    implements AaaService{

}




