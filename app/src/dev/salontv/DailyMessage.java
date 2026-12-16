package dev.salontv;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Random;

/** One positive message per day for Hélène, in France: offline, random order, no repeat until all have been shown. */
final class DailyMessage {
    static final String[] ALL={
        // Confiance et parcours
        "Hélène, ton expérience est une richesse que personne ne peut t’enlever.",
        "Sois fière du chemin parcouru, Hélène, et curieuse de la suite.",
        "Hélène, tu as le droit de prendre toute ta place.",
        "Ta voix compte, Hélène : exprime-toi avec assurance.",
        "Fais-toi confiance, Hélène : tu as déjà traversé tant de choses.",
        "Hélène, tu n’as rien à prouver, seulement ta vie à savourer.",
        "Chaque année t’a rendue un peu plus toi-même, Hélène.",
        "Hélène, tu es la femme que tu as mis des années à devenir.",
        "Tes choix t’appartiennent, Hélène : assume-les avec douceur.",
        "Ta force est tranquille, Hélène, mais elle est bien là.",
        "Hélène, regarde ton parcours avec tendresse.",
        "Tu es capable d’apprendre à tout âge, Hélène.",
        "Hélène, tu mérites le respect que tu donnes aux autres.",
        "Ton regard sur le monde est unique et précieux, Hélène.",
        "Hélène, ose dire oui à ce qui te fait envie.",
        "Tu peux dire non sans te justifier, Hélène.",
        "Hélène, tu es assez, exactement comme tu es.",
        "Tes réussites, petites et grandes, méritent d’être célébrées, Hélène.",
        "Hélène, tu portes en toi plus de ressources que tu ne l’imagines.",
        "Aujourd’hui, Hélène, parle-toi comme à ta meilleure amie.",
        // Beauté et rapport à soi
        "Ton sourire est le plus beau de tes bijoux, Hélène.",
        "Hélène, tes rides racontent tes rires.",
        "Tu es belle de tout ce que tu as vécu, Hélène.",
        "Ton élégance, Hélène, c’est d’être toi.",
        "Hélène, remercie ton corps pour tout ce qu’il te permet de vivre.",
        "Habille-toi de couleurs, de confiance et de bonne humeur, Hélène.",
        "Hélène, tu rayonnes quand tu es fidèle à toi-même.",
        "Prendre soin de toi n’est pas un luxe, Hélène, c’est une évidence.",
        "Avance à ton rythme, Hélène : c’est le bon.",
        "Hélène, accorde-toi du repos sans culpabiliser.",
        "Ta beauté n’a pas d’âge, Hélène, elle a une histoire.",
        "Hélène, offre-toi aujourd’hui la douceur que tu offres aux autres.",
        // Sérénité
        "Laisse partir ce que tu ne peux pas changer, Hélène.",
        "Respire, Hélène, ralentis, profite.",
        "Hélène, la paix commence par un instant rien qu’à toi.",
        "Choisis le calme plutôt que l’inquiétude, Hélène.",
        "Une chose à la fois, Hélène, et tout devient plus léger.",
        "Hélène, tout n’a pas besoin d’être parfait pour que tu sois bien.",
        "Aujourd’hui, Hélène, dépose ce qui est trop lourd.",
        "Hélène, fais de la place pour ce qui te fait du bien.",
        "Le silence aussi peut être une belle compagnie, Hélène.",
        "Pardonne-toi, Hélène, et avance le cœur plus léger.",
        "Ce moment suffit, Hélène. Tu es là, et c’est bien.",
        "Hélène, accueille cette journée avec douceur.",
        "Ton temps est précieux, Hélène : donne-le à ce qui compte.",
        "Après chaque nuit, Hélène, la lumière revient.",
        // Joie et petits plaisirs
        "Un petit plaisir par jour, Hélène, c’est déjà une belle vie.",
        "Aujourd’hui, Hélène, cherche le beau : tu vas le trouver.",
        "Hélène, garde intacte ta capacité à t’émerveiller.",
        "Une chanson, un café, un rayon de soleil : le bonheur est là, Hélène.",
        "Hélène, autorise-toi à rire fort et à danser dans la cuisine.",
        "La joie n’a pas d’âge, Hélène, la tienne non plus.",
        "Hélène, continue de collectionner les bons moments.",
        "Aujourd’hui mérite bien ta plus jolie tasse, Hélène.",
        "Hélène, n’attends pas une grande occasion pour être heureuse.",
        "La journée commence, Hélène, et elle peut encore te surprendre.",
        "Savoure ce que tu as, Hélène, sans renoncer à tes rêves.",
        "Hélène, il y a toujours une bonne raison de sourire aujourd’hui.",
        "Sème de la bonne humeur, Hélène, elle finit toujours par fleurir.",
        "Le meilleur moment pour profiter, Hélène, c’est maintenant.",
        // Élan et projets
        "Hélène, il n’est jamais trop tard pour commencer quelque chose de beau.",
        "Tes plus belles idées ne sont pas toutes derrière toi, Hélène.",
        "Hélène, tu as encore mille choses à découvrir.",
        "Un petit pas aujourd’hui, Hélène, vaut mieux qu’un grand pas un jour.",
        "Ta curiosité te garde vivante, Hélène.",
        "Hélène, offre-toi le droit d’essayer, et même de recommencer.",
        "Cette décennie est à toi, Hélène : écris-la à ta façon.",
        "Hélène, tes envies ont autant d’importance que tes devoirs.",
        "Tu peux changer d’avis, de cap et de coiffure, Hélène.",
        "Hélène, ouvre la porte aux belles surprises.",
        "Chaque matin est une page blanche, Hélène, et tu as de jolis crayons.",
        "Rêve encore, Hélène, et rêve grand.",
        "La liberté te va très bien, Hélène.",
        "Aujourd’hui, Hélène, fais une chose rien que pour toi.",
        // Liens
        "Hélène, tu es entourée de plus d’amour que tu ne le vois parfois.",
        "Ta présence fait du bien à ceux que tu aimes, Hélène.",
        "Un mot gentil peut illuminer une journée, Hélène, la tienne aussi.",
        "Hélène, choisis les personnes qui te font grandir et rire.",
        "L’amour que tu donnes laisse des traces, Hélène.",
        "Hélène, tu peux demander de l’aide : c’est aussi une force.",
        "Appelle aujourd’hui quelqu’un qui te fait sourire, Hélène.",
        "Hélène, transmets ce que tu sais, et apprends encore des autres.",
        "Les belles amitiés se bonifient avec le temps, Hélène.",
        "Hélène, tu es aimée pour ce que tu es, pas pour ce que tu fais.",
        // Gratitude
        "Hélène, dis merci à celle que tu étais d’avoir tenu bon.",
        "Remercie la vie pour ses détours autant que pour ses cadeaux, Hélène.",
        "Trois choses vont bien aujourd’hui, Hélène : prends le temps de les voir.",
        "Ta vie est pleine de trésors tout simples, Hélène.",
        "Ce soir, Hélène, endors-toi avec au moins un joli souvenir.",
        // Citations du domaine public (texte exact, prénom hors guillemets) et proverbes
        "Hélène, « le plus grand secret pour le bonheur, c’est d’être bien avec soi. » Fontenelle",
        "Hélène, « le rire, c’est le soleil ; il chasse l’hiver du visage humain. » Victor Hugo",
        "Pour toi, Hélène : « Mon métier et mon art, c’est vivre. » Montaigne",
        "Pour toi, Hélène : « Il faut cultiver notre jardin. » Voltaire",
        "Hélène, « patience et longueur de temps font plus que force ni que rage. » La Fontaine",
        "Hélène, « le cœur a ses raisons que la raison ne connaît point. » Pascal",
        "Après la pluie, le beau temps, Hélène. (Proverbe)",
        "Petit à petit, Hélène, l’oiseau fait son nid. (Proverbe)",
        "Qui vivra verra, Hélène. (Proverbe)",
        "Tout vient à point à qui sait attendre, Hélène. (Proverbe)",
        "Vouloir, c’est pouvoir, Hélène. (Proverbe)",
    };
    static String today(){return on(LocalDate.now(ZoneId.of("Europe/Paris")));}
    /** The full-screen reveal belongs to the morning: a late evening past midnight does not use it up. */
    static String revealDay(ZonedDateTime now){return now.withZoneSameInstant(ZoneId.of("Europe/Paris")).minusHours(5).toLocalDate().toString();}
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
