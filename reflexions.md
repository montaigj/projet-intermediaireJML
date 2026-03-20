Reflexion 1 : 
Réflexion R1 - Vous avez un attribut nom (le nom d’espèce, ex. “Canard Flamme”) et un attribut surnom (donné par le dresseur, ex. “Gérard”). Si deux canards sont tous les deux des “Canard Flamme”, ils partagent le même nom, les mêmes PV de base, la même attaque de base… Pourtant, dans votre code, ces valeurs communes sont dupliquées dans chaque instance. Voyez-vous le problème ?

Cela entraine une duplication inutile si l'on crée 1000 canards alors on aura 1000 fois la même attaque pareil pour la plante 

Reflexion 2:
Le compilateur voit que cible est de type CanardDeCombat. Aucune de vos surcharges n’accepte un CanardDeCombat.
Même si à l’exécution cible est un CanardEau, la surcharge est ré-solue à la compilation d’après le type déclaré, pas le type réel. C’est la différence fondamentale entre surcharge (choix statique, à la compilation) et redéfinition (choix dynamique, à l’exécution).Cette tentative échoue. Comment s’en sortir ?

On peut s'en sortir avec le double dispatch : la méthode attaquer() appelle cible.etreAttaquePar(this), ce qui permet d'exécuter la bonne surcharge selon le type réel de l'attaquant et de la cible.

Reflexion 3:
Le double dispatch fonctionne parfaitement pour la table des multiplicateurs, mais il y a un coût : il faut créer N méthodes etreAttaquePar pour chaque type. Avec N types, on a N² méthodes de multiplicateurs. Si on ajoute un 5ème type (Électrique), il faut :
(a) Créer la classe CanardElectrique avec ses 4 méthodes etreAttaquePar
(b) Ajouter une méthode etreAttaquePar(CanardElectrique) dans CanardDeCombat
(c) La redéfinir dans chacune des sous-classes existantes qui a un multiplicateur ≠ 1.0 face à Électrique
C'est du polymorphisme pur, mais c'est lourd. Avec 18 types, cela devient rapidement unmaintainable.

Reflexion 4:
Les interfaces Soignable et Combattant ont un rôle crucial : elles permettent au système d'accepter n'importe quel objet qui implémente ces contrats. Pourquoi s'embêter ? Parce que demain, on voudrait peut-être des robots de combat, des dresseurs, des objets qui soignent. Ces interfaces rendent cela possible sans modifier le code de Arene. C'est la puissance de l'abstraction : découpler le comportement de l'implémentation concrète.

Reflexion 5:
Le CanardConfus est un CanardEau avec un comportement modifié : confusion aléatoire à chaque attaque. Mais imaginez un CanardFeu confus, ou un CanardPlante confus. Il faudrait créer CanardFeuConfus, CanardPlantConfus, etc. Combien de classes pour 4 types × 3 comportements spéciaux ? 12 classes ! C'est l'explosion combinatoire de l'héritage. La Partie B résoudra ce problème avec la composition.

Reflexion 6:
Pour la régénération des canards Plante dans l'Arene, on doit tester if (canard instanceof CanardPlante). C'est un instanceof "utile" ou un signe de mauvaise conception ? Mieux vaudrait une méthode finDeTour() redéfinie dans chaque sous-classe (vide par défaut, active pour Plante et futurs types). Si on ajoute un CanardGlace qui perd des PV chaque tour à cause du dégel, on fait un override et c'est tout. Pas de instanceof, du polymorphisme pur : chaque canard sait comment se débrouiller en fin de tour.

Reflexion 7 (Partie B):
Avant de coder la Partie B, pensez-y : dans la Partie A, le type d'un canard est déterminé par sa classe (CanardFeu, CanardEau…). Dans la Partie B, ce sera un attribut (une Enum TypeCanard). Cela a des conséquences majeures :
(a) Ajouter un nouveau type : juste une ligne dans l'Enum, pas une nouvelle classe
(b) Changer de type à l'exécution : possible ! Un canard peut muter de CanardFeu à CanardEau
(c) Elimination des instanceof : la logique est dans l'Enum et la composition, pas dans les classes
C'est le passage de l'héritage (rigide, hiérarchique) à la composition (flexible, extensible).
