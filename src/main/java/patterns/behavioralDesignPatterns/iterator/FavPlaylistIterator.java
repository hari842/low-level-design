package patterns.behavioralDesignPatterns.iterator;

public class FavPlaylistIterator implements IPlaylistIterator{

    public Playlist playlist;
    public int index;


    public FavPlaylistIterator(Playlist playlist)
    {
        this.playlist = playlist;
        index = 0;
    }


    @Override 
    public boolean hasNext()
    {
        while( index < playlist.getSongs().size())
        {
            if(playlist.getSongs().get(index).contains("Fav"))
            {
                return true;
            }
            index++;
        }
        return false;
    }

    @Override 
    public String next()
    {
        return playlist.getSongs().get(index++);
    }
    
}
