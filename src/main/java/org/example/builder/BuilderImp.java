package org.example.builder;

public class BuilderImp {
    private final String name;
    private final String email;
    private final int age;
    private final String address;
    private final String phone;
    private final boolean isActive;

    public BuilderImp(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.age = builder.age;
        this.address = builder.address;
        this.phone = builder.phone;
        this.isActive = builder.isActive;
    }

    public static class Builder{
        private final String name;
        private final String email;
        private int age;
        private String address;
        private String phone;
        private boolean isActive;


        public Builder(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public Builder age(int age){
            this.age= age;
            return this;
        }

        public Builder address(String address){
            this.address= address;
            return this;
        }

        public Builder phone(String phone){
            this.phone= phone;
            return this;
        }

        public Builder isActive(boolean isActive){
            this.isActive= isActive;
            return this;
        }

        public BuilderImp build(){
            return new BuilderImp(this);
        }
    }
}
