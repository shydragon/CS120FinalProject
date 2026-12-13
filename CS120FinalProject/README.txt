This project is a code that could be used by a cat shelter to manage information about the cats and kittens in their care and their vet appointments. I also added notes within the code to explain specific parts of the code.

Main:
	This is the Main class file. I included some example code to demonstrate how the classes work.

Cat:
	This is a class to store and utilize information about cats. A Cat object has fields for its name, age, sex, and description. It also initializes Booleans for whether the cat is fixed or vaccinated that are false by default, a VetAppointment object, an empty ArrayList for kittens, and a StringBuilder for notes. These can all be set with class methods or left blank if not relevant.

Kitten:
	This is a subclass of Cat that includes another Cat variable for the kitten's mother if it has one. It also uses an alternative method for converting the age variable to a string that uses weeks instead of years, and includes information about its mother and the size of its litter in its printInfo method.

VetAppointment:
	This is a class to store and utilize information for vet appointments. It includes fields for the cat that has the appointment, the date and time of the appointment, and the name of the vet. Like the Cat class, it also initializes a StringBuilder for notes.