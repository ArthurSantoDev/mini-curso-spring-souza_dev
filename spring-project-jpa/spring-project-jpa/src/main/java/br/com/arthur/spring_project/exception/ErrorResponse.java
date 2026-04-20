package br.com.arthur.spring_project.exception;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ErrorResponse {

    private String message;
    private Integer status;

}
