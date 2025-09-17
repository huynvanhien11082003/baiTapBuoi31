package com.cybersoft.demospringboot10.config;

import com.cybersoft.demospringboot10.entity.Role;
import com.cybersoft.demospringboot10.entity.User;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration //Khai báo đây là file cấu hình cho Spring quét ở tầng config
public class IOCConfig {

    @Value("${user.username}")
    private String username;

    @Value("${role.name}")
    private String roleName;

    //@Bean : Khai báo cho Spring biết đây là nơi khai báo các Bean(Đối tượng) gán sẵn giá trị và đưa lên IOC Container
    @Bean("nguyenvana") //Đặt tên cho Bean, nếu không đặt tên thì Bean sẽ là tên hàm
    public User user(){
        System.out.println("Khởi tạo Bean User");
        User user = new User();
        user.setId(1);
        user.setFirstName("Nguyễn Văn A");
        return user;
    }
    //Ambigous
    @Bean("tranvanc")
    @Primary //Khi có nhiều Bean có cùng kiểu dữ liệu, @Primary sẽ ưu tiên lấy Bean có @Primary
    public User user2(){
        System.out.println("Khởi tạo Bean User2 ");
        User user = new User();
        user.setId(2);
        user.setFirstName("Trần Văn C");
        return user;
    }

    @Bean
    public Role role(@Qualifier("nguyenvana") User user, User user2){
        Role role = new Role();
        role.setId(1);
        role.setName("Admin");
        role.setUsername(user.getFirstName());
        System.out.println("Khởi tạo bean role " + user.getFirstName() + " " + user2.getFirstName());
        return role;
    }



}
