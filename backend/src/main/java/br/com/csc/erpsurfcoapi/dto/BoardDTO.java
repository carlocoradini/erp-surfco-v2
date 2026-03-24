package br.com.csc.erpsurfcoapi.dto;

import br.com.csc.erpsurfcoapi.entity.ClientEntity;
import br.com.csc.erpsurfcoapi.entity.ProductionStep;

import java.nio.file.Path;

public record BoardDTO(

        Long id,

        String model,

        String size,

        String currentStep,

        String client
) {

        public Long getId() {
                return id;
        }


        public String getModel() {
                return model;
        }


        public String getSize() {
                return size;
        }


        public String getCurrentStep() {
                return currentStep;
        }


        public String getClient() {
                return client;
        }

}