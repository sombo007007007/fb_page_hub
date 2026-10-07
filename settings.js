const settings = {
  appName: 'FB Page Hub',
  environment: process.env.NODE_ENV || 'development',
  apiBaseUrl: process.env.API_BASE_URL || 'http://localhost:8080',
  debug: process.env.NODE_ENV !== 'production',
  defaultLocale: 'en',
  features: {
    registration: true,
    login: true,
  },
};

module.exports = settings;
