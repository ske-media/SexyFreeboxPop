package dev.salontv;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Random;

/** One positive message per day in France: offline, random order, no repeat until all have been shown. */
final class DailyMessage {
    static final String[] ALL={
        // Confiance et parcours
        "Mon expérience est une richesse que personne ne peut m’enlever.",
        "Je suis fière du chemin parcouru, et curieuse de la suite.",
        "J’ai le droit de prendre toute ma place.",
        "Ma voix compte, et je m’exprime avec assurance.",
        "Je me fais confiance : j’ai déjà traversé tant de choses.",
        "Je n’ai rien à prouver, seulement ma vie à savourer.",
        "Chaque année m’a rendue un peu plus moi-même.",
        "Je suis la femme que j’ai mis des années à devenir.",
        "Mes choix m’appartiennent, et je les assume avec douceur.",
        "Ma force est tranquille, mais elle est bien là.",
        "Je regarde mon parcours avec tendresse.",
        "Je suis capable d’apprendre à tout âge.",
        "Je mérite le respect que je donne aux autres.",
        "Mon regard sur le monde est unique et précieux.",
        "J’ose dire oui à ce qui me fait envie.",
        "Je sais dire non sans me justifier.",
        "Je suis assez, exactement comme je suis.",
        "Mes réussites, petites et grandes, méritent d’être célébrées.",
        "Je porte en moi plus de ressources que je ne l’imagine.",
        "Aujourd’hui, je me parle comme à ma meilleure amie.",
        // Beauté et rapport à soi
        "Mon sourire est le plus beau de mes bijoux.",
        "Mes rides racontent mes rires.",
        "Je suis belle de tout ce que j’ai vécu.",
        "Mon élégance, c’est d’être moi.",
        "Je remercie mon corps pour tout ce qu’il me permet de vivre.",
        "Je m’habille de couleurs, de confiance et de bonne humeur.",
        "Je rayonne quand je suis fidèle à moi-même.",
        "Prendre soin de moi n’est pas un luxe, c’est une évidence.",
        "J’avance à mon rythme, et c’est le bon.",
        "Je m’accorde du repos sans culpabiliser.",
        "Ma beauté n’a pas d’âge, elle a une histoire.",
        "Je m’offre aujourd’hui la douceur que j’offre aux autres.",
        // Sérénité
        "Je laisse partir ce que je ne peux pas changer.",
        "Je respire, je ralentis, je profite.",
        "La paix commence par un instant rien qu’à moi.",
        "Je choisis le calme plutôt que l’inquiétude.",
        "Une chose à la fois, et tout devient plus léger.",
        "Je n’ai pas besoin que tout soit parfait pour être bien.",
        "Aujourd’hui, je dépose ce qui est trop lourd.",
        "Je fais de la place pour ce qui me fait du bien.",
        "Le silence aussi peut être une belle compagnie.",
        "Je me pardonne, et j’avance le cœur plus léger.",
        "Ce moment suffit. Je suis là, et c’est bien.",
        "J’accueille cette journée avec douceur.",
        "Mon temps est précieux, je le donne à ce qui compte.",
        "Après chaque nuit, la lumière revient.",
        // Joie et petits plaisirs
        "Un petit plaisir par jour, c’est déjà une belle vie.",
        "Aujourd’hui, je cherche le beau, et je vais le trouver.",
        "Je garde intacte ma capacité à m’émerveiller.",
        "Une chanson, un café, un rayon de soleil : le bonheur est là.",
        "Je m’autorise à rire fort et à danser dans la cuisine.",
        "La joie n’a pas d’âge, la mienne non plus.",
        "Je collectionne les bons moments.",
        "Aujourd’hui mérite bien ma plus jolie tasse.",
        "Je n’attends pas une grande occasion pour être heureuse.",
        "La journée commence, et elle peut encore me surprendre.",
        "Je savoure ce que j’ai, sans renoncer à mes rêves.",
        "Il y a toujours une bonne raison de sourire aujourd’hui.",
        "Je sème de la bonne humeur, elle finit toujours par fleurir.",
        "Le meilleur moment pour profiter, c’est maintenant.",
        // Élan et projets
        "Il n’est jamais trop tard pour commencer quelque chose de beau.",
        "Mes plus belles idées ne sont pas toutes derrière moi.",
        "J’ai encore mille choses à découvrir.",
        "Un petit pas aujourd’hui vaut mieux qu’un grand pas un jour.",
        "Ma curiosité me garde vivante.",
        "Je m’offre le droit d’essayer, et même de recommencer.",
        "Cette décennie est à moi, je l’écris à ma façon.",
        "Mes envies ont autant d’importance que mes devoirs.",
        "Je peux changer d’avis, de cap et de coiffure.",
        "J’ouvre la porte aux belles surprises.",
        "Chaque matin est une page blanche, et j’ai de jolis crayons.",
        "Je rêve encore, et je rêve grand.",
        "La liberté me va très bien.",
        "Aujourd’hui, je fais une chose rien que pour moi.",
        // Liens
        "Je suis entourée de plus d’amour que je ne le vois parfois.",
        "Ma présence fait du bien à ceux que j’aime.",
        "Un mot gentil peut illuminer une journée, la mienne aussi.",
        "Je choisis les personnes qui me font grandir et rire.",
        "L’amour que je donne laisse des traces.",
        "Je peux demander de l’aide, c’est aussi une force.",
        "J’appelle aujourd’hui quelqu’un qui me fait sourire.",
        "Je transmets ce que je sais, et j’apprends encore des autres.",
        "Les belles amitiés se bonifient avec le temps.",
        "Je suis aimée pour ce que je suis, pas pour ce que je fais.",
        // Gratitude
        "Merci à celle que j’étais d’avoir tenu bon.",
        "Je remercie la vie pour ses détours autant que pour ses cadeaux.",
        "Trois choses vont bien aujourd’hui : je prends le temps de les voir.",
        "Ma vie est pleine de trésors tout simples.",
        "Ce soir, je m’endormirai avec au moins un joli souvenir.",
        // Citations du domaine public et proverbes
        "« Le plus grand secret pour le bonheur, c’est d’être bien avec soi. » Fontenelle",
        "« Le rire, c’est le soleil ; il chasse l’hiver du visage humain. » Victor Hugo",
        "« Mon métier et mon art, c’est vivre. » Montaigne",
        "« Il faut cultiver notre jardin. » Voltaire",
        "« Patience et longueur de temps font plus que force ni que rage. » La Fontaine",
        "« Le cœur a ses raisons que la raison ne connaît point. » Pascal",
        "Après la pluie, le beau temps. (Proverbe)",
        "Petit à petit, l’oiseau fait son nid. (Proverbe)",
        "Qui vivra verra. (Proverbe)",
        "Tout vient à point à qui sait attendre. (Proverbe)",
        "Vouloir, c’est pouvoir. (Proverbe)",
    };
    static String today(){return on(LocalDate.now(ZoneId.of("Europe/Paris")));}
    static String on(LocalDate date){
        long day=date.toEpochDay();
        return ALL[order(Math.floorDiv(day,(long)ALL.length))[(int)Math.floorMod(day,(long)ALL.length)]];
    }
    /** Same shuffle for a whole round, so a restart never changes the message of the day. */
    private static int[] order(long round){
        int[] order=shuffle(round);
        // A new round must not open with the message that closed the previous one.
        if(order[0]==shuffle(round-1)[ALL.length-1]){int first=order[0];order[0]=order[1];order[1]=first;}
        return order;
    }
    private static int[] shuffle(long round){
        int[] order=new int[ALL.length];Random random=new Random(round*7919L+60);
        for(int i=0;i<order.length;i++)order[i]=i;
        for(int i=order.length-1;i>0;i--){int j=random.nextInt(i+1),swap=order[i];order[i]=order[j];order[j]=swap;}
        return order;
    }
}
