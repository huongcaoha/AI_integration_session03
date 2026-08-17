package org.example.session03.controller;

import org.example.session03.model.entity.BookingDetail;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/bookings")

public class BookingController {
    private final ChatClient chatClient ;

    public BookingController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("Bạn là lễ tân khách sạn , hãy lấy thông tin từ khách hàng và chuyển đổi sang đối tượng BookingDetail , nếu dữ liệu chưa đủ thì hãy hoiir lại khách , tuyệt đối không bịa ra thông tin.")
                .build();
    }

    @GetMapping
    public BookingDetail getInfoBooking(@RequestParam String userChat){
       BookingDetail newBookingDetail = chatClient.prompt()
               .user(userChat)
               .call()
               .entity(BookingDetail.class);

        assert newBookingDetail != null;
        if (newBookingDetail.getCustomerName() == null
               || newBookingDetail.getRoomType().isEmpty()
               || newBookingDetail.getNumberOfNights() == null
               || newBookingDetail.getSpecialRequests().isEmpty()
               || newBookingDetail.getCheckInDate().isEmpty()){
           throw new IllegalArgumentException("Thông tin dữ liệu cần phải có : tên khách hàng , loại phòng , số đêm , yêu cầu đặc biệt , ngày checkin");
       }
       return newBookingDetail;
    }
}
