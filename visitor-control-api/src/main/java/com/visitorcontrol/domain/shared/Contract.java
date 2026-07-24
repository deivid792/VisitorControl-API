package com.visitorcontrol.domain.shared;

import java.time.LocalDate;
import java.util.Collection;
import java.util.regex.Pattern;

public class Contract extends Notifiable {

    public Contract requires(){
        return this;
    }

    public Contract isNotNull(Object value, String Key){
        if(value == null){
            addNotification(Key, "O valor não pode ser nulo");
        }
        return this;
    }

    public Contract isNotNullOrWhiteSpace(String key, String value){
        if(value == null || value.isBlank()){
            addNotification(key, "O valor não pode ser nulo ou ter espaços em branco.");
        }
        return this;
    }

    public Contract isNotNullOrWhiteSpaceList(String key, Collection<?> values){
        if(values != null){
            for(var value : values){
                if(value == null || value.toString().isBlank()){
                    addNotification(key, "O campo não pode ser nulo ou ter espaços em branco.");
                }
            }
        }
        return this;
    }

    public Contract minLength(String key, int min, String value){
        if(value != null && value.length() < min){
            addNotification(key, "A quantidade mínima de caracteres é " + min);
        }
        return this;
    }

    public Contract maxLength(String key,int max, String value ){
        if(value!= null && value.length() > max){
            addNotification(key, "A quantidade máxima de caracteres é" + max);
        }
        return this;
    }

    public Contract hasLength(String value, int equal, String key) {
        if (value != null && value.length() != equal) {
            addNotification(key, "A quantidade de caracteres deve ser igual a " + equal);
        }
        return this;
    }

    public Contract isRepeatedSequence(String value, String key) {
        if (value != null && value.length() > 1) {
            // Verifica se todos os caracteres da string são iguais
            boolean allEqual = value.chars().allMatch(c -> c == value.charAt(0));
            if (allEqual) {
                addNotification(key, "O valor não deve conter todos os caracteres iguais.");
            }
        }
        return this;
    }

    public Contract validCnpj(String value, String key) {
        if (value != null && (!value.isEmpty())) {
            // Remove caracteres não numéricos caso venha com máscara
            String cleanCnpj = value.replaceAll("\\D", "");
            if (cleanCnpj.length() != 14 || !validateDigitCalculation(cleanCnpj)) {
                addNotification(key, "CNPJ inválido.");
            }
        }
        return this;
    }

    private static boolean validateDigitCalculation(String cnpj) {
        int[] multiplicator1 = { 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 };
        int[] multiplicator2 = { 6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 };

        String tempCnpj = cnpj.substring(0, 12);
        int sum = 0;

        for (int i = 0; i < 12; i++) {
            sum += (tempCnpj.charAt(i) - '0') * multiplicator1[i];
        }

        int remainder = sum % 11;
        remainder = remainder < 2 ? 0 : 11 - remainder;

        String digit = String.valueOf(remainder);
        tempCnpj += digit;
        sum = 0;

        for (int i = 0; i < 13; i++) {
            sum += (tempCnpj.charAt(i) - '0') * multiplicator2[i];
        }

        remainder = sum % 11;
        remainder = remainder < 2 ? 0 : 11 - remainder;

        digit += remainder;

        return cnpj.endsWith(digit);
    }

    public Contract isEmail(String value, String key) {
        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (value != null && value.length() <= 254 && !Pattern.matches(regex, value)) {
            addNotification(key, "Formato de E-mail inválido.");
        }
        return this;
    }

    public Contract isStrongPassword(String value, String key) {
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*(),.?\":{}|<>]).+$";
        if (value != null && value.length() <= 20 && !Pattern.matches(regex, value)) {
            addNotification(key, "A senha deve conter maiúsculas, minúsculas, números e caracteres especiais.");
        }
        return this;
    }

    public Contract hasNoSpaces(String value, String key) {
        if (value != null && value.contains(" ")) {
            addNotification(key, "Não pode haver espaços em branco no meio.");
        }
        return this;
    }

    public Contract isPhoneNumber(String value, String key) {
        String regex = "^(\\+55\\s?)?(\\(?\\d{2}\\)?\\s?)?\\d{4,5}-?\\d{4}$";
        if (value != null && value.length() <= 20 && !Pattern.matches(regex, value)) {
            addNotification(key, "O formato do telefone é inválido. Use (XX) XXXXX-XXXX ou +55XXXXXXXXXXX.");
        }
        return this;
    }

    public Contract phoneLengthBetween(String value, String key) {
        if (value != null && (value.length() < 10 || value.length() > 13)) {
            addNotification(key, "O número de telefone deve ter entre 10 e 13 dígitos.");
        }
        return this;
    }

    public Contract greaterOrEqualToToday(String key, LocalDate date) {
        if (date != null && date.isBefore(LocalDate.now())) {
            addNotification(key, date + " A visita não pode ser no passado.");
        }
        return this;
    }
}

