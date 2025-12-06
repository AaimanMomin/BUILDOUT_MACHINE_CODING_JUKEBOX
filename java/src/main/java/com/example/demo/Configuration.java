package com.example.demo;

import com.example.demo.commands.AddSongCommand;
import com.example.demo.commands.AddSongToPlaylistCommand;
import com.example.demo.commands.CommandKeyword;
import com.example.demo.commands.CommandRegistry;
import com.example.demo.commands.CreateGreetingCommand;
import com.example.demo.commands.CreatePlaylistCommand;
import com.example.demo.commands.DeletePlaylistCommand;
import com.example.demo.commands.DeleteSongFromPlaylistCommand;
import com.example.demo.commands.GetGreetingCommand;
import com.example.demo.commands.ListGreetingCommand;
import com.example.demo.commands.ListSongsCommand;
import com.example.demo.commands.LoadPlaylistCommand;
import com.example.demo.commands.NextSongCommand;
import com.example.demo.commands.PlaySongCommand;
import com.example.demo.commands.PreviousSongCommand;
import com.example.demo.commands.StopSongCommand;
import com.example.demo.repositories.GreetingRepository;
import com.example.demo.repositories.IGreetingRepository;
import com.example.demo.repositories.IPlaylistRepository;
import com.example.demo.repositories.ISongRepository;
import com.example.demo.repositories.PlaylistRepository;
import com.example.demo.repositories.SongRepository;
import com.example.demo.services.GreetingService;
import com.example.demo.services.PlayerService;
import com.example.demo.services.PlaylistService;
import com.example.demo.services.SongService;

public class Configuration {
            // Singleton Pattern
            //create an object of Single Configuration Object
            private static Configuration instance = new Configuration();

            //make the constructor private so that this class cannot be
            //instantiated
            private Configuration(){}

            //Get the only object available
            public static Configuration getInstance(){
                return instance;
            }

            
    		// Initialize repositories
            private final IGreetingRepository greetingRepository = new GreetingRepository();
            private final ISongRepository songRepository = new SongRepository();
            private final IPlaylistRepository playlistRepository = new PlaylistRepository();
            
    
            // Initialize services
            private final GreetingService greetingService = new GreetingService(greetingRepository);
            private final SongService songService = new SongService(songRepository);
            private final PlaylistService playlistService = new PlaylistService(playlistRepository, songService);
            private final PlayerService playerService = new PlayerService();

            // Initialize commands
            private final CreateGreetingCommand createGreetingCommand = new CreateGreetingCommand(greetingService);
            private final ListGreetingCommand listGreetingCommand = new ListGreetingCommand(greetingService);
            private final GetGreetingCommand  getGreetingCommand = new GetGreetingCommand(greetingService);
            private final AddSongCommand addSongCommand = new AddSongCommand(songService);
            private final ListSongsCommand listSongsCommand = new ListSongsCommand(songService);
            private final CreatePlaylistCommand createPlaylistCommand = new CreatePlaylistCommand(playlistService);
            private final AddSongToPlaylistCommand addSongToPlaylistCommand = new AddSongToPlaylistCommand(playlistService);
            private final DeleteSongFromPlaylistCommand deleteSongFromPlaylistCommand = new DeleteSongFromPlaylistCommand(playlistService);
            private final DeletePlaylistCommand deletePlaylistCommand = new DeletePlaylistCommand(playlistService, playerService);
            private final LoadPlaylistCommand loadPlaylistCommand = new LoadPlaylistCommand(playlistService, playerService);
            private final PlaySongCommand playSongCommand = new PlaySongCommand(playerService);
            private final NextSongCommand nextSongCommand = new NextSongCommand(playerService);
            private final PreviousSongCommand previousSongCommand = new PreviousSongCommand(playerService);
            private final StopSongCommand stopSongCommand = new StopSongCommand(playerService);

            // Initialize commandRegistery
            private final CommandRegistry commandRegistry = new CommandRegistry();

            // Register commands 
            private void registerCommands(){
                commandRegistry.registerCommand(CommandKeyword.CREATE_GREETING_COMMAND.getName(),createGreetingCommand);
                commandRegistry.registerCommand(CommandKeyword.LIST_GREETING_COMMAND.getName(),listGreetingCommand);
                commandRegistry.registerCommand(CommandKeyword.GET_GREETING_COMMAND.getName(),getGreetingCommand);
                commandRegistry.registerCommand("ADD_SONG", addSongCommand);
                commandRegistry.registerCommand("LIST_SONGS", listSongsCommand);
                commandRegistry.registerCommand("CREATE_PLAYLIST", createPlaylistCommand);
                commandRegistry.registerCommand("ADD_SONG_TO_PLAYLIST", addSongToPlaylistCommand);
                commandRegistry.registerCommand("DELETE_SONG_FROM_PLAYLIST", deleteSongFromPlaylistCommand);
                commandRegistry.registerCommand("DELETE_PLAYLIST", deletePlaylistCommand);
                commandRegistry.registerCommand("LOAD_PLAYLIST", loadPlaylistCommand);
                commandRegistry.registerCommand("PLAY_SONG", playSongCommand);
                commandRegistry.registerCommand("NEXT_SONG", nextSongCommand);
                commandRegistry.registerCommand("PREVIOUS_SONG", previousSongCommand);
                commandRegistry.registerCommand("STOP_SONG", stopSongCommand);
            }
            
            public CommandRegistry getCommandRegistry(){
                registerCommands();
                return commandRegistry;
            }
}
