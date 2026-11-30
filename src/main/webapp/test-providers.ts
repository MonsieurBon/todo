import { provideIcons } from './app/core/icons';

/**
 * What every spec gets, as the app does from its config. The icons are registered when the app
 * starts, so a component rendered without them logs an error for each icon it shows.
 */
export default [provideIcons()];
