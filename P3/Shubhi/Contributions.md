## Section 5.1

### FR-05
The system shall generate a password according to supported requirements selected by the user
* **Component:** Password
* **Location:** `Password.java:23`
* **Commit:** `bd6c56f`
* **Status:** Drifts

### FR-06
The system shall display a strength evaluation for a password entered by the user
* **Component:** Password
* **Location:** `Password.java:69`
* **Commit:** `bd6c56f`
* **Status:** Drifts


## 5.2
FR-05
The system generates a password based on pre-decided password requirements instead of user entered requirements. 
The user has less control on the password type. For future iterations, we will add this feature to allow the user to pick lengths and allowed characters as an add-on to preset requirements. 
FR-06
The system generates a strength evaluation only for the generated password, not the user’s entered password. 
The user can not verify their own password’s strength. Future iterations would have the password strength output update even as the user is typing in their password. 

## 6
Passwords openly traverse throughout the code (ie a function will easily return the plaintext version of a password)
It is easy to hack the program to get the user’s credentials. 
Rewrite so there is minimal contact with the plaintext password and instead it is an encrypted version that is used across the program. 

## 8
Member
What I produced · where to verify it · one thing I got wrong and fixed
Shubhi Kohli
I wrote the code for GenerateController.java and Password.java. I also made modifications to the onAddClick() function in VaultController.java. This is visible in PR#25. One thing I got wrong was how the user would be seeking feedback from the user as to wether a password was acceptable or not (this original code was committed at commit bd6c56f (the GenerateCOntroller constructor is different). I rewrote the code so instead of asking the user for feedback the user can simply click the regenerate button (so I rewrote the constructor so the askForPassword() function is called directly from the VaultController.java instead. 




