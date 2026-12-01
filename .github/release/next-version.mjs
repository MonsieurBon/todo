// The checkout is the repository: semantic-release checks that it may push even in a dry
// run, and no token exists yet. The version comes from its API, since its log also prints
// every commit message.
import semanticRelease from 'semantic-release';

const result = await semanticRelease(
  {
    dryRun: true,
    repositoryUrl: process.cwd(),
    plugins: ['@semantic-release/commit-analyzer'],
  },
  { stdout: process.stderr },
);
console.log(result ? result.nextRelease.version : '');
