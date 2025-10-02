non-static method -> depends on Objects.
if you want to call from static method, of course you have to convert static (this class).
Main obj = new Main();
Animal cat = new Animal();

Static method: 
    Classname.staticValue/staticMethod(); 