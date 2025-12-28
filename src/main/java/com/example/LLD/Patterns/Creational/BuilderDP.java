package com.example.LLD.Patterns.Creational;


// This is pretty simple exapmle extend fields, make them complex, optional and add logics it will start looking copmlex yet maintainable


public class BuilderDP {

    public static void main(String[] args) {
        User user = new User.UserBuilder().name("Abhay").build();
        User newU = new User("Abhay", null);
        System.out.println(user.name);
        System.out.println(user.surname);
        System.out.println(newU.name);
        System.out.println(newU.surname);
    }
    static class User{
        private String name;
        private String surname;

        private User(UserBuilder builder){
            this.name = builder.name;
            this.surname = builder.surname;
        }

        User (String name, String surname){
            this.name = name;
            this.surname = surname;
        }

        static class UserBuilder{
            private String name;
            private String surname;
            private String email;
            private int age;
            private boolean isAdmin;

            public UserBuilder name(String name){
                this.name = name;
                return this;
            }

            public UserBuilder surname(String surname){
                this.surname = surname;
                return this;
            }

            public User build(){
                return new User(this);
            }

        }
    }
}
