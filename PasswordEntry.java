package com.example.passmanager;

public class PasswordEntry {

        private String site;
        private String username;
        private String password;

        public PasswordEntry(String site, String username, String password) {
            this.site = site;
            this.username = username;
            this.password = password;
        }

        //get methods used for deletion
        public String getSite() { return site; }
        public String getUsername() { return username; }
        public String getPassword() { return password; }

        //setting methods so user can edit later on if incorrect or needing an update
        public void setSite(String site) { this.site = site; }
        public void setUsername(String username) { this.username = username; }
        public void setPassword(String password) { this.password = password; }

}
