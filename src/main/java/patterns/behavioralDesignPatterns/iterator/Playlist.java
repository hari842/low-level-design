package patterns.behavioralDesignPatterns.iterator;

import java.util.ArrayList;
import java.util.List;


public class Playlist {

    List<String> songs;

    public Playlist()
    {
        this.songs = new ArrayList<>();
    }

    public void add(String songToBeAdded)
    {
        songs.add(songToBeAdded);
    }


    public IPlaylistIterator getIterator(String name)
    {
         switch(name){
            case "Simple":
                return new SimplePlaylistIterator(this);
            case "Fav":
                return new FavPlaylistIterator(this);
            default:
                return null;    
        }
    }



    public List<String> getSongs()
    {
        return songs;
    }


    

}
