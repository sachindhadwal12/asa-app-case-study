export const buttonStyle = {
  fontSize: '14px',
  fontWeight: 'bold',
  textTransform: 'none',
  '&:hover': {
    backgroundColor: 'transparent',
    '& .MuiSvgIcon-root': {
      color: '#D20F27',
    },
  },
};
export const backgroundStyle = (url) => ({
  width: '100%',
  height: '400px',
  backgroundImage: `url(${url})`,
  backgroundSize: 'cover',
  backgroundPosition: 'center',
  display: 'flex',
  justifyContent: 'center',
  alignItems: 'center',
  color: '#fff',
});
