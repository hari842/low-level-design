package patterns.behavioralDesignPatterns.iterator;

public class SimplePlaylistIterator implements IPlaylistIterator {

    public Playlist playlist;
    public int index;


    public SimplePlaylistIterator(Playlist playlist)
    {
        this.playlist = playlist;
        index = 0;
    }


    @Override 
    public boolean hasNext()
    {
        return index < playlist.getSongs().size();
    }

    @Override 
    public String next()
    {
        return playlist.getSongs().get(index++);
    }

    
}
