package patterns.behavioralDesignPatterns.iterator;

public class IteratorDesignPattern {

    public static void main(String[] args)
    {
        Playlist playlist = new Playlist();
        playlist.add("Song 1");
        playlist.add("Song 2");
        playlist.add("Song 3 Fav");
        playlist.add("Song 4");
        playlist.add("Song 5 Fav");


        // Simple Playlist Iterator
        System.out.println("Simple Playlist Iterator : " );
        IPlaylistIterator sIPlaylistIterator = playlist.getIterator("Simple");
        while(sIPlaylistIterator.hasNext())
        {
           System.out.println("Playing: " + sIPlaylistIterator.next());
        }



        System.out.println("Favourite Playlist Iterator : " );
        IPlaylistIterator favlistIterator = playlist.getIterator("Fav");
        while(favlistIterator.hasNext())
        {
           System.out.println("Playing: " + favlistIterator.next());
        }
    }
    
}
